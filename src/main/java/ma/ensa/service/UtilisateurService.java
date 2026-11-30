
package ma.ensa.service;

import ma.ensa.dao.UtilisateurDAO;
import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.util.PasswordUtil;

import java.util.List;

public class UtilisateurService {

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();


    public String creerUtilisateur(Utilisateur utilisateur) {

        // 1. Vérifier les champs obligatoires
        if (utilisateur.getNom() == null || utilisateur.getNom().isBlank()
                || utilisateur.getPrenom() == null || utilisateur.getPrenom().isBlank()
                || utilisateur.getEmail() == null || utilisateur.getEmail().isBlank()
                || utilisateur.getRole() == null) {

            throw new IllegalArgumentException("Tous les champs sont obligatoires.");
        }

        // 2. Vérifier si l'email existe déjà
        if (utilisateurDAO.trouverParEmail(utilisateur.getEmail().trim()) != null) {
            throw new IllegalArgumentException("Cette adresse email existe déjà.");
        }

        // 3. Générer un mot de passe aléatoire de 8 caractères
        String motDePasse = PasswordUtil.genererMotDePasse();

        // 4. Hacher le mot de passe avant l'enregistrement
        utilisateur.setMotDePasse(
                PasswordUtil.hasher(motDePasse)
        );

        // 5. Enregistrer l'utilisateur dans la base de données
        utilisateurDAO.ajouter(utilisateur);

        // 6. Retourner le mot de passe généré
        return motDePasse;
    }


    public List<Utilisateur> obtenirTous() {
        return utilisateurDAO.trouverTous();
    }

    public Utilisateur obtenirParId(Long id) {
        return utilisateurDAO.trouverParId(id);
    }

    public void supprimerUtilisateur(Long id) {
        utilisateurDAO.supprimer(id);
    }
}
