
package ma.ensa.service;

import ma.ensa.dao.UtilisateurDAO;
import ma.ensa.enums.Role;
import ma.ensa.model.Utilisateur;
import ma.ensa.util.PasswordUtil;

import java.util.List;

public class UtilisateurService {

    private final UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    // Création d'un utilisateur par l'administrateur
    public String creerUtilisateur(Utilisateur utilisateur) {

        verifierInformations(utilisateur);

        if (utilisateurDAO.trouverParEmail(
                utilisateur.getEmail().trim()) != null) {
            throw new IllegalArgumentException(
                    "Cette adresse email existe déjà."
            );
        }

        String motDePasse = PasswordUtil.genererMotDePasse();

        utilisateur.setEmail(utilisateur.getEmail().trim());
        utilisateur.setMotDePasse(PasswordUtil.hasher(motDePasse));

        utilisateurDAO.ajouter(utilisateur);

        return motDePasse;
    }

    // Inscription publique d'un professeur ou étudiant
    public void inscrireUtilisateur(Utilisateur utilisateur,
                                    String motDePasse) {

        verifierInformations(utilisateur);

        // Interdire la création publique d'un compte ADMIN
        if (utilisateur.getRole() != Role.PROF
                && utilisateur.getRole() != Role.ETUDIANT) {
            throw new IllegalArgumentException(
                    "Vous pouvez créer uniquement un compte professeur ou étudiant."
            );
        }

        if (motDePasse == null || motDePasse.isBlank()) {
            throw new IllegalArgumentException(
                    "Le mot de passe est obligatoire."
            );
        }

        if (motDePasse.length() < 8) {
            throw new IllegalArgumentException(
                    "Le mot de passe doit contenir au moins 8 caractères."
            );
        }

        String email = utilisateur.getEmail().trim();

        if (utilisateurDAO.trouverParEmail(email) != null) {
            throw new IllegalArgumentException(
                    "Cette adresse email existe déjà."
            );
        }

        utilisateur.setEmail(email);
        utilisateur.setMotDePasse(PasswordUtil.hasher(motDePasse));

        utilisateurDAO.ajouter(utilisateur);
    }

    // Vérifier les informations communes
    private void verifierInformations(Utilisateur utilisateur) {

        if (utilisateur == null
                || utilisateur.getNom() == null
                || utilisateur.getNom().isBlank()
                || utilisateur.getPrenom() == null
                || utilisateur.getPrenom().isBlank()
                || utilisateur.getEmail() == null
                || utilisateur.getEmail().isBlank()
                || utilisateur.getRole() == null) {

            throw new IllegalArgumentException(
                    "Tous les champs sont obligatoires."
            );
        }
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
