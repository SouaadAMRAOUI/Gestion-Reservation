
package ma.ensa.service;

import ma.ensa.dao.IndisponibiliteDAO;
import ma.ensa.model.Indisponibilite;

import java.time.LocalDate;
import java.util.List;

public class IndisponibiliteService {

    private final IndisponibiliteDAO indisponibiliteDAO =
            new IndisponibiliteDAO();

    // Ajouter une indisponibilité
    public void ajouter(Indisponibilite indisponibilite) {

        // 1. Vérifier les informations obligatoires
        if (indisponibilite == null
                || indisponibilite.getDate() == null
                || indisponibilite.getHeureDebut() == null
                || indisponibilite.getHeureFin() == null
                || indisponibilite.getSalle() == null
                || indisponibilite.getSalle().getId() == null
                || indisponibilite.getMotif() == null
                || indisponibilite.getMotif().isBlank()) {

            throw new IllegalArgumentException(
                    "Veuillez remplir tous les champs obligatoires."
            );
        }

        // 2. Vérifier la date
        if (indisponibilite.getDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date d'indisponibilité ne peut pas être passée."
            );
        }

        // 3. Vérifier les horaires
        if (!indisponibilite.getHeureDebut().isBefore(
                indisponibilite.getHeureFin())) {

            throw new IllegalArgumentException(
                    "L'heure de début doit être avant l'heure de fin."
            );
        }

        // 4. Enregistrer l'indisponibilité
        indisponibiliteDAO.ajouter(indisponibilite);
    }

    // Consulter toutes les indisponibilités
    public List<Indisponibilite> obtenirToutes() {
        return indisponibiliteDAO.trouverToutes();
    }

    // Supprimer une indisponibilité
    public void supprimer(Long id) {

        if (id == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de l'indisponibilité est obligatoire."
            );
        }

        indisponibiliteDAO.supprimer(id);
    }
}
