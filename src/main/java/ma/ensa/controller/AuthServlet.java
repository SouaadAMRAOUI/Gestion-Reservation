
package ma.ensa.controller;

import ma.ensa.enums.Role;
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

    // Afficher le choix du type de compte
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {


        String type = request.getParameter("type");

        if ("admin".equals(type)) {

            request.getRequestDispatcher(
                    "/WEB-INF/views/loginAdmin.jsp"
            ).forward(request, response);

        } else if ("utilisateur".equals(type)) {

            request.getRequestDispatcher(
                    "/WEB-INF/views/choixAction.jsp"
            ).forward(request, response);

        } else if ("connexion".equals(type)) {

            request.getRequestDispatcher(
                    "/WEB-INF/views/loginUtilisateur.jsp"
            ).forward(request, response);

        } else {

            request.getRequestDispatcher(
                    "/WEB-INF/views/choixCompte.jsp"
            ).forward(request, response);
        }

    }

    // Traiter la connexion
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String motDePasse = request.getParameter("motDePasse");
        String typeCompte = request.getParameter("typeCompte");

        Utilisateur utilisateur;

        if ("admin".equals(typeCompte)) {
            utilisateur = authService.connecterAdmin(email, motDePasse);
        } else {
            utilisateur = authService.connecter(email, motDePasse);

            // Un compte ADMIN ne peut pas utiliser
            // le formulaire de connexion utilisateur.
            if (utilisateur != null &&
                    utilisateur.getRole() == Role.ADMIN) {
                utilisateur = null;
            }
        }

        if (utilisateur != null) {

            HttpSession session = request.getSession(true);
            request.changeSessionId();

            if (utilisateur.getRole() == Role.ADMIN) {
                session.setAttribute("admin", utilisateur);

                response.sendRedirect(
                        request.getContextPath() + "/utilisateurs"
                );

            } else {
                session.setAttribute("utilisateur", utilisateur);

                response.sendRedirect(
                        request.getContextPath() + "/accueilUtilisateur"
                );
            }

        } else {

            request.setAttribute(
                    "erreur",
                    "Email ou mot de passe incorrect."
            );

            if ("admin".equals(typeCompte)) {
                request.getRequestDispatcher(
                        "/WEB-INF/views/loginAdmin.jsp"
                ).forward(request, response);
            } else {
                request.getRequestDispatcher(
                        "/WEB-INF/views/loginUtilisateur.jsp"
                ).forward(request, response);
            }
        }
    }
}
