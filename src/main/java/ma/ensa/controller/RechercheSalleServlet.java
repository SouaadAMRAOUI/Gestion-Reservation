
package ma.ensa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensa.dao.BatimentDAO;
import ma.ensa.dao.EquipementDAO;
import ma.ensa.service.SalleService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/rechercher-salles")
public class RechercheSalleServlet extends HttpServlet {

    private final SalleService salleService = new SalleService();
    private final BatimentDAO batimentDAO = new BatimentDAO();
    private final EquipementDAO equipementDAO = new EquipementDAO();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
                session.getAttribute("utilisateur") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            // Récupération des critères
            String capaciteParam = request.getParameter("capacite");
            String batimentParam = request.getParameter("batimentId");
            String equipementParam = request.getParameter("equipementId");

            String dateParam = request.getParameter("date");
            String debutParam = request.getParameter("heureDebut");
            String finParam = request.getParameter("heureFin");

            Integer capacite = null;
            Long batimentId = null;
            Long equipementId = null;

            LocalDate date = null;
            LocalTime heureDebut = null;
            LocalTime heureFin = null;

            if (capaciteParam != null && !capaciteParam.isBlank()) {
                capacite = Integer.parseInt(capaciteParam);

                if (capacite < 1) {
                    throw new IllegalArgumentException(
                            "La capacité doit être supérieure à zéro.");
                }
            }

            if (batimentParam != null && !batimentParam.isBlank()) {
                batimentId = Long.parseLong(batimentParam);
            }

            if (equipementParam != null && !equipementParam.isBlank()) {
                equipementId = Long.parseLong(equipementParam);
            }

            // Les trois champs de disponibilité sont nécessaires ensemble
            boolean dateRenseignee = dateParam != null && !dateParam.isBlank();
            boolean debutRenseigne = debutParam != null && !debutParam.isBlank();
            boolean finRenseignee = finParam != null && !finParam.isBlank();

            boolean disponibiliteDemandee =
                    dateRenseignee || debutRenseigne || finRenseignee;

            if (disponibiliteDemandee &&
                    !(dateRenseignee && debutRenseigne && finRenseignee)) {
                throw new IllegalArgumentException(
                        "Pour vérifier la disponibilité, renseignez la date, " +
                                "l'heure de début et l'heure de fin.");
            }

            if (disponibiliteDemandee) {
                date = LocalDate.parse(dateParam);
                heureDebut = LocalTime.parse(debutParam);
                heureFin = LocalTime.parse(finParam);

                if (!date.isAfter(LocalDate.now())) {
                    throw new IllegalArgumentException(
                            "Choisissez une date future.");
                }

                if (!heureDebut.isBefore(heureFin)) {
                    throw new IllegalArgumentException(
                            "L'heure de début doit être avant l'heure de fin.");
                }
            }

            // Recherche avec les critères sélectionnés
            request.setAttribute("salles",
                    salleService.rechercherSalles(
                            capacite,
                            batimentId,
                            equipementId,
                            date,
                            heureDebut,
                            heureFin
                    ));

        } catch (NumberFormatException | java.time.format.DateTimeParseException e) {
            request.setAttribute("erreur",
                    "Veuillez vérifier les valeurs des filtres.");
            request.setAttribute("salles", java.util.Collections.emptyList());

        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            request.setAttribute("salles", java.util.Collections.emptyList());
        }

        // Recharger les listes pour les menus déroulants
        request.setAttribute("batiments", batimentDAO.trouverTous());
        request.setAttribute("equipements", equipementDAO.trouverTous());

        // Conserver les valeurs choisies dans le formulaire
        request.setAttribute("capacite", request.getParameter("capacite"));
        request.setAttribute("batimentId", request.getParameter("batimentId"));
        request.setAttribute("equipementId", request.getParameter("equipementId"));
        request.setAttribute("date", request.getParameter("date"));
        request.setAttribute("heureDebut", request.getParameter("heureDebut"));
        request.setAttribute("heureFin", request.getParameter("heureFin"));

        request.getRequestDispatcher(
                "/WEB-INF/views/salles/recherche.jsp"
        ).forward(request, response);
    }
}
