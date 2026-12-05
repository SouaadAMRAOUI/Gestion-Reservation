
package ma.ensa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import ma.ensa.model.Indisponibilite;
import ma.ensa.model.Salle;
import ma.ensa.model.Utilisateur;
import ma.ensa.service.IndisponibiliteService;
import ma.ensa.service.SalleService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/admin/indisponibilites")
public class IndisponibiliteServlet extends HttpServlet {

    private final IndisponibiliteService indisponibiliteService =
            new IndisponibiliteService();

    private final SalleService salleService = new SalleService();

    // Afficher la liste et le formulaire
    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur admin = (Utilisateur)
                request.getSession().getAttribute("admin");

        if (admin == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        request.setAttribute(
                "indisponibilites",
                indisponibiliteService.obtenirToutes()
        );

        request.setAttribute(
                "salles",
                salleService.obtenirToutes()
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/indisponibilites/liste.jsp"
        ).forward(request, response);
    }

    // Ajouter ou supprimer une indisponibilité
    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        Utilisateur admin = (Utilisateur)
                request.getSession().getAttribute("admin");

        if (admin == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {

                Long salleId = Long.parseLong(
                        request.getParameter("salleId")
                );

                Salle salle = salleService.obtenirParId(salleId);

                if (salle == null) {
                    throw new IllegalArgumentException(
                            "Salle introuvable."
                    );
                }

                LocalDate date = LocalDate.parse(
                        request.getParameter("date")
                );

                LocalTime heureDebut = LocalTime.parse(
                        request.getParameter("heureDebut")
                );

                LocalTime heureFin = LocalTime.parse(
                        request.getParameter("heureFin")
                );

                String motif = request.getParameter("motif");

                Indisponibilite indisponibilite =
                        new Indisponibilite(
                                date,
                                heureDebut,
                                heureFin,
                                motif,
                                salle
                        );

                indisponibiliteService.ajouter(indisponibilite);

            } else if ("supprimer".equals(action)) {

                Long id = Long.parseLong(
                        request.getParameter("id")
                );

                indisponibiliteService.supprimer(id);

            } else {
                throw new IllegalArgumentException(
                        "Action non reconnue."
                );
            }

            response.sendRedirect(
                    request.getContextPath()
                            + "/admin/indisponibilites?succes=1"
            );

        } catch (Exception e) {

            request.setAttribute("erreur", e.getMessage());

            request.setAttribute(
                    "indisponibilites",
                    indisponibiliteService.obtenirToutes()
            );

            request.setAttribute(
                    "salles",
                    salleService.obtenirToutes()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/indisponibilites/liste.jsp"
            ).forward(request, response);
        }
    }
}
