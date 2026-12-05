
package ma.ensa.controller;

import ma.ensa.model.Utilisateur;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/accueilUtilisateur")
public class AccueilUtilisateurServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        // Vérifier si l'utilisateur est connecté
        if (session == null ||
                session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        Utilisateur utilisateur =
                (Utilisateur) session.getAttribute("utilisateur");

        request.setAttribute("utilisateur", utilisateur);

        request.getRequestDispatcher(
                "/WEB-INF/views/accueilUtilisateur.jsp"
        ).forward(request, response);
    }
}
