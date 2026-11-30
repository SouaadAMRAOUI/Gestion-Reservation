
package ma.ensa.controller;

import ma.ensa.dao.BatimentDAO;
import ma.ensa.model.Batiment;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/batiments")
public class BatimentServlet extends HttpServlet {

    private BatimentDAO batimentDAO;

    @Override
    public void init() {
        batimentDAO = new BatimentDAO();
    }

    // Afficher, modifier ou supprimer
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if (action == null || action.equals("liste")) {

            // Afficher tous les bâtiments
            List<Batiment> batiments = batimentDAO.trouverTous();

            request.setAttribute("batiments", batiments);

            request.getRequestDispatcher(
                    "/WEB-INF/views/batiments/liste.jsp"
            ).forward(request, response);

        } else if (action.equals("ajouter")) {

            // Afficher le formulaire d'ajout
            request.getRequestDispatcher(
                    "/WEB-INF/views/batiments/formulaire.jsp"
            ).forward(request, response);

        } else if (action.equals("modifier")) {

            // Récupérer le bâtiment à modifier
            Long id = Long.parseLong(request.getParameter("id"));

            Batiment batiment = batimentDAO.trouverParId(id);

            if (batiment == null) {
                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Bâtiment introuvable"
                );
                return;
            }

            request.setAttribute("batiment", batiment);

            request.getRequestDispatcher(
                    "/WEB-INF/views/batiments/formulaire.jsp"
            ).forward(request, response);

        } else if (action.equals("supprimer")) {

            // Supprimer un bâtiment
            Long id = Long.parseLong(request.getParameter("id"));

            batimentDAO.supprimer(id);

            response.sendRedirect(
                    request.getContextPath() + "/batiments"
            );
        }
    }

    // Ajouter ou modifier
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        Batiment batiment = new Batiment();
        batiment.setNom(request.getParameter("nom"));

        if ("modifier".equals(action)) {

            Long id = Long.parseLong(request.getParameter("id"));
            batiment.setId(id);

            batimentDAO.modifier(batiment);

        } else {

            batimentDAO.ajouter(batiment);
        }

        response.sendRedirect(
                request.getContextPath() + "/batiments"
        );
    }
}
