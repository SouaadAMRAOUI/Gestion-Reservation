
package ma.ensa.service;

import ma.ensa.dao.BatimentDAO;
import ma.ensa.dao.SalleDAO;
import ma.ensa.enums.TypeSalle;
import ma.ensa.model.Batiment;
import ma.ensa.model.Salle;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class SalleService {

    private final SalleDAO salleDAO = new SalleDAO();
    private final BatimentDAO batimentDAO = new BatimentDAO();

    // Récupérer toutes les salles
    public List<Salle> obtenirToutes() {
        return salleDAO.trouverTous();
    }

    // Récupérer une salle
    public Salle obtenirParId(Long id) {
        return salleDAO.trouverParId(id);
    }

    // Ajouter une salle
    public void ajouter(String nom, int capacite,
                        TypeSalle type, Long batimentId) {

        valider(nom, capacite, type, batimentId);

        Batiment batiment = batimentDAO.trouverParId(batimentId);

        if (batiment == null) {
            throw new IllegalArgumentException(
                    "Le bâtiment sélectionné n'existe pas.");
        }

        Salle salle = new Salle(
                nom.trim(), capacite, type, batiment
        );

        salleDAO.ajouter(salle);
    }

    // Modifier une salle
    public void modifier(Long id, String nom, int capacite,
                         TypeSalle type, Long batimentId) {

        if (id == null || obtenirParId(id) == null) {
            throw new IllegalArgumentException(
                    "La salle demandée n'existe pas.");
        }

        valider(nom, capacite, type, batimentId);

        Batiment batiment = batimentDAO.trouverParId(batimentId);

        if (batiment == null) {
            throw new IllegalArgumentException(
                    "Le bâtiment sélectionné n'existe pas.");
        }

        Salle salle = new Salle(
                nom.trim(), capacite, type, batiment
        );

        salle.setId(id);

        salleDAO.modifier(salle);
    }

    // Supprimer une salle
    public void supprimer(Long id) {
        if (id == null || obtenirParId(id) == null) {
            throw new IllegalArgumentException(
                    "La salle demandée n'existe pas.");
        }

        salleDAO.supprimer(id);
    }

    // Vérifier les données avant l'enregistrement
    private void valider(String nom, int capacite,
                         TypeSalle type, Long batimentId) {

        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom de la salle est obligatoire.");
        }

        if (capacite <= 0) {
            throw new IllegalArgumentException(
                    "La capacité doit être supérieure à zéro.");
        }

        if (type == null) {
            throw new IllegalArgumentException(
                    "Veuillez choisir un type de salle.");
        }

        if (batimentId == null) {
            throw new IllegalArgumentException(
                    "Veuillez choisir un bâtiment.");
        }
    }


    //pour la recherche filter


    public List<Salle> rechercherSalles(
            Integer capacite,
            Long batimentId,
            Long equipementId,
            LocalDate date,
            LocalTime heureDebut,
            LocalTime heureFin) {

        return salleDAO.rechercherSalles(
                capacite,
                batimentId,
                equipementId,
                date,
                heureDebut,
                heureFin
        );
    }

}
