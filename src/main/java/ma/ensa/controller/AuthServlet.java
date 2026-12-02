
package ma.ensa.controller;

import ma.ensa.model.Utilisateur;
import ma.ensa.service.AuthService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/login")
public class AuthServlet extends HttpServlet {

    private final AuthService authService = new AuthService();

    // Afficher la page de connexion
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher("/WEB-INF/views/login.jsp")
                .forward(request, response);
    }

    // Traiter la connexion
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");

        Utilisateur admin =
                authService.connecterAdmin(email, motDePasse);

        if (admin != null) {

            // Créer une nouvelle session²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²²
            HttpSession session = request.getSession(true);

            // Éviter la fixation de session
            request.changeSessionId();

            session.setAttribute("admin", admin);

            // Rediriger vers la gestion des utilisateurs
            response.sendRedirect(
                    request.getContextPath() + "/utilisateurs"
            );

        } else {
            request.setAttribute(
                    "erreur",
                    "Email ou mot de passe incorrect."
            );

            request.getRequestDispatcher("/WEB-INF/views/login.jsp")
                    .forward(request, response);
        }
    }

}

