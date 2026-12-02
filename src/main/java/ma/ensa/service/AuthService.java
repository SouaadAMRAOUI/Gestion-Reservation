
package ma.ensa.service;

import ma.ensa.dao.UtilisateurDAO;
import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.util.PasswordUtil;

public class AuthService {

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    // Connexion de l'administrateur
    public Utilisateur connecterAdmin(String email, String motDePasse) {

        if (email == null || email.isBlank()
                || motDePasse == null || motDePasse.isBlank()) {
            return null;
        }

        // Rechercher l'utilisateur par email
        Utilisateur utilisateur =
                utilisateurDAO.trouverParEmail(email.trim());

        // Vérifier si l'utilisateur existe
        if (utilisateur == null) {
            return null;
        }

        // Vérifier son rôle
        if (utilisateur.getRole() != Role.ADMIN) {
            return null;
        }

        // Vérifier le mot de passe
        String motDePasseHache = PasswordUtil.hasher(motDePasse);

        if (!motDePasseHache.equals(utilisateur.getMotDePasse())) {
            return null;
        }

        return utilisateur;
    }
}
