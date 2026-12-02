
package ma.ensa.controller;

import ma.ensa.dao.EquipementDAO;
import ma.ensa.dao.SalleDAO;
import ma.ensa.service.SalleEquipementService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/salle-equipements")
public class SalleEquipementServlet extends HttpServlet {

    private final SalleEquipementService service =
            new SalleEquipementService();

    private final SalleDAO salleDAO = new SalleDAO();
    private final EquipementDAO equipementDAO = new EquipementDAO();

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

        try {
            Long salleId = Long.parseLong(
                    request.getParameter("salleId"));

            request.setAttribute("salle",
                    salleDAO.trouverParId(salleId));

            request.setAttribute("associations",
                    service.obtenirParSalle(salleId));

            request.setAttribute("equipements",
                    equipementDAO.trouverTous());

            request.getRequestDispatcher(
                    "/WEB-INF/views/equipements/associations.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            response.sendError(400,
                    "Impossible de charger les équipements de cette salle.");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) return;

        request.setCharacterEncoding("UTF-8");

        try {
            Long salleId = Long.parseLong(
                    request.getParameter("salleId"));

            String action = request.getParameter("action");

            if ("ajouter".equals(action)) {

                Long equipementId = Long.parseLong(
                        request.getParameter("equipementId"));

                int quantite = Integer.parseInt(
                        request.getParameter("quantite"));

                service.enregistrer(
                        salleId, equipementId, quantite);

            } else if ("supprimer".equals(action)) {

                Long id = Long.parseLong(
                        request.getParameter("id"));

                service.supprimer(id);

            }

            response.sendRedirect(
                    request.getContextPath()
                            + "/salle-equipements?salleId=" + salleId
            );

        } catch (Exception e) {
            e.printStackTrace();
            response.sendError(400,
                    "Erreur lors de la gestion des équipements.");
        }
    }
}
