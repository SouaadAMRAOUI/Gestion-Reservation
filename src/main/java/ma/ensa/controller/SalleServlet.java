
package ma.ensa.controller;

import ma.ensa.dao.BatimentDAO;
import ma.ensa.enums.TypeSalle;
import ma.ensa.model.Salle;
import ma.ensa.service.SalleService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@WebServlet("/salles")
public class SalleServlet extends HttpServlet {

    private final SalleService salleService = new SalleService();
    private final BatimentDAO batimentDAO = new BatimentDAO();


    // Vérifier que l'utilisateur est administrateur
    private boolean verifierAdmin(HttpServletRequest request,
                                  HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }

        return true;
    }

    // Afficher la liste ou le formulaire
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) {
            return;
        }

        String action = request.getParameter("action");

        try {
            if (action == null || "liste".equals(action)) {

                request.setAttribute(
                        "salles", salleService.obtenirToutes());

                request.getRequestDispatcher(
                        "/WEB-INF/views/salles/liste.jsp"
                ).forward(request, response);

            } else if ("ajouter".equals(action)) {

                preparerFormulaire(request);

                request.getRequestDispatcher(
                        "/WEB-INF/views/salles/formulaire.jsp"
                ).forward(request, response);

            } else if ("modifier".equals(action)) {

                Long id = Long.parseLong(request.getParameter("id"));
                Salle salle = salleService.obtenirParId(id);

                if (salle == null) {
                    response.sendError(404, "Salle introuvable");
                    return;
                }

                request.setAttribute("salle", salle);
                preparerFormulaire(request);

                request.getRequestDispatcher(
                        "/WEB-INF/views/salles/formulaire.jsp"
                ).forward(request, response);

            } else if ("supprimer".equals(action)) {

                Long id = Long.parseLong(request.getParameter("id"));
                salleService.supprimer(id);

                response.sendRedirect(
                        request.getContextPath() + "/salles"
                );
            }

        } catch (NumberFormatException e) {
            response.sendError(400, "Identifiant invalide");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erreur", e.getMessage());

            request.setAttribute(
                    "salles", salleService.obtenirToutes());

            request.getRequestDispatcher(
                    "/WEB-INF/views/salles/liste.jsp"
            ).forward(request, response);
        }
    }

    // Ajouter ou modifier une salle
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) {
            return;
        }

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        try {
            String nom = request.getParameter("nom");

            int capacite = Integer.parseInt(
                    request.getParameter("capacite"));

            TypeSalle type = TypeSalle.valueOf(
                    request.getParameter("type"));

            Long batimentId = Long.parseLong(
                    request.getParameter("batimentId"));

            if ("modifier".equals(action)) {

                Long id = Long.parseLong(
                        request.getParameter("id"));

                salleService.modifier(
                        id, nom, capacite, type, batimentId);

            } else if ("ajouter".equals(action)) {

                salleService.ajouter(
                        nom, capacite, type, batimentId);

            } else {
                response.sendError(400, "Action inconnue");
                return;
            }

            response.sendRedirect(
                    request.getContextPath() + "/salles"
            );

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            preparerFormulaire(request);

            request.getRequestDispatcher(
                    "/WEB-INF/views/salles/formulaire.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute(
                    "erreur",
                    "Une erreur est survenue. Vérifiez les données et les dépendances."
            );

            preparerFormulaire(request);

            request.getRequestDispatcher(
                    "/WEB-INF/views/salles/formulaire.jsp"
            ).forward(request, response);
        }
    }

    // Préparer les listes nécessaires au formulaire
    private void preparerFormulaire(HttpServletRequest request) {
        request.setAttribute(
                "batiments", batimentDAO.trouverTous());

        request.setAttribute(
                "typesSalle", Arrays.asList(TypeSalle.values()));
    }
}
