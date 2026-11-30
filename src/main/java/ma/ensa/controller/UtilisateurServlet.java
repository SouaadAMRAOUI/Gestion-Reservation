
package ma.ensa.controller;

import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.service.UtilisateurService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/utilisateurs")
public class UtilisateurServlet extends HttpServlet {

    private final UtilisateurService utilisateurService =
            new UtilisateurService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        String action = request.getParameter("action");

        if ("nouveau".equals(action)) {
            request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs/formulaire.jsp"
            ).forward(request, response);

        } else {
            request.setAttribute(
                    "utilisateurs",
                    utilisateurService.obtenirTous()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs/liste.jsp"
            ).forward(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        try {
            Utilisateur utilisateur = new Utilisateur();

            utilisateur.setNom(request.getParameter("nom"));
            utilisateur.setPrenom(request.getParameter("prenom"));
            utilisateur.setEmail(request.getParameter("email"));

            Role role = Role.valueOf(request.getParameter("role"));
            utilisateur.setRole(role);

            String motDePasse =
                    utilisateurService.creerUtilisateur(utilisateur);

            request.setAttribute("motDePasseGenere", motDePasse);

            request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs/formulaire.jsp"
            ).forward(request, response);

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs/formulaire.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();

            request.setAttribute(
                    "erreur",
                    "Une erreur est survenue lors de la création."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/utilisateurs/formulaire.jsp"
            ).forward(request, response);
        }
    }
}
