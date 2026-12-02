
package ma.ensa.controller;

import ma.ensa.model.Equipement;
import ma.ensa.service.EquipementService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/equipements")
public class EquipementServlet extends HttpServlet {

    private final EquipementService service = new EquipementService();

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

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) return;

        String action = request.getParameter("action");

        try {
            if ("ajouter".equals(action)) {
                request.getRequestDispatcher(
                        "/WEB-INF/views/equipements/formulaire.jsp"
                ).forward(request, response);

            } else if ("modifier".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                Equipement equipement = service.obtenirParId(id);

                if (equipement == null) {
                    response.sendError(404, "Équipement introuvable");
                    return;
                }

                request.setAttribute("equipement", equipement);

                request.getRequestDispatcher(
                        "/WEB-INF/views/equipements/formulaire.jsp"
                ).forward(request, response);

            } else if ("supprimer".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                service.supprimer(id);

                response.sendRedirect(request.getContextPath() + "/equipements");

            } else {
                afficherListe(request, response);
            }

        } catch (NumberFormatException e) {
            response.sendError(400, "Identifiant invalide");
        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("erreur", e.getMessage());
            afficherListe(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) return;

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String nom = request.getParameter("nom");
        String description = request.getParameter("description");

        try {
            if ("ajouter".equals(action)) {
                service.ajouter(nom, description);

            } else if ("modifier".equals(action)) {
                Long id = Long.parseLong(request.getParameter("id"));
                service.modifier(id, nom, description);

            } else {
                response.sendError(400, "Action inconnue");
                return;
            }

            response.sendRedirect(request.getContextPath() + "/equipements");

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute("erreur", e.getMessage());

            if ("modifier".equals(action)) {
                try {
                    Long id = Long.parseLong(request.getParameter("id"));
                    request.setAttribute("equipement", service.obtenirParId(id));
                } catch (Exception ignored) {
                    // L'identifiant n'est pas valide.
                }
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/equipements/formulaire.jsp"
            ).forward(request, response);
        }
    }

    private void afficherListe(HttpServletRequest request,
                               HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("equipements", service.obtenirTous());

        request.getRequestDispatcher(
                "/WEB-INF/views/equipements/liste.jsp"
        ).forward(request, response);
    }
}
