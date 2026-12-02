
package ma.ensa.controller;

import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.service.UtilisateurService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/inscription")
public class InscriptionServlet extends HttpServlet {

    private final UtilisateurService utilisateurService =
            new UtilisateurService();

    // Afficher le formulaire d'inscription
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(
                "/WEB-INF/views/inscription.jsp"
        ).forward(request, response);
    }

    // Traiter l'inscription
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String nom = request.getParameter("nom");
        String prenom = request.getParameter("prenom");
        String email = request.getParameter("email");
        String roleString = request.getParameter("role");
        String motDePasse = request.getParameter("motDePasse");
        String confirmation = request.getParameter("confirmation");

        try {

            // Vérifier la confirmation du mot de passe
            if (motDePasse == null ||
                    !motDePasse.equals(confirmation)) {

                throw new IllegalArgumentException(
                        "Les deux mots de passe ne correspondent pas."
                );
            }

            // Créer un nouvel utilisateur
            Utilisateur utilisateur = new Utilisateur();

            utilisateur.setNom(nom);
            utilisateur.setPrenom(prenom);
            utilisateur.setEmail(email);

            // Vérifier le rôle
            Role role = Role.valueOf(roleString);

            if (role != Role.PROF && role != Role.ETUDIANT) {
                throw new IllegalArgumentException(
                        "Rôle non autorisé."
                );
            }

            utilisateur.setRole(role);

            // Enregistrer l'utilisateur
            utilisateurService.inscrireUtilisateur(
                    utilisateur,
                    motDePasse
            );

            // Afficher le message de succès
            request.setAttribute(
                    "messageSucces",
                    "Votre compte a été créé avec succès. Vous pouvez maintenant vous connecter."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/loginUtilisateur.jsp"
            ).forward(request, response);

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());

            request.getRequestDispatcher(
                    "/WEB-INF/views/inscription.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            log("Erreur lors de l'inscription", e);

            request.setAttribute(
                    "erreur",
                    "Une erreur est survenue lors de la création du compte."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/inscription.jsp"
            ).forward(request, response);
        }
    }
}
