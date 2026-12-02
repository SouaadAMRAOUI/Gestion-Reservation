
package ma.ensa.service;

import ma.ensa.dao.UtilisateurDAO;
import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.util.PasswordUtil;

public class AuthService {

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    // Connexion de tous les types d'utilisateurs
    public Utilisateur connecter(String email, String motDePasse) {

        if (email == null || email.isBlank()
                || motDePasse == null || motDePasse.isBlank()) {
            return null;
        }

        Utilisateur utilisateur =
                utilisateurDAO.trouverParEmail(email.trim());

        if (utilisateur == null) {
            return null;
        }

        String motDePasseHache = PasswordUtil.hasher(motDePasse);

        if (!motDePasseHache.equals(utilisateur.getMotDePasse())) {
            return null;
        }

        return utilisateur;
    }

    // Connexion réservée à l'administrateur
    public Utilisateur connecterAdmin(String email, String motDePasse) {

        Utilisateur utilisateur = connecter(email, motDePasse);

        if (utilisateur == null || utilisateur.getRole() != Role.ADMIN) {
            return null;
        }

        return utilisateur;
    }
}
