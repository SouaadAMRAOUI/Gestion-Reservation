
package ma.ensa.service;

import ma.ensa.dao.EquipementDAO;
import ma.ensa.model.Equipement;

import java.util.List;

public class EquipementService {

    private final EquipementDAO equipementDAO = new EquipementDAO();

    public List<Equipement> obtenirTous() {
        return equipementDAO.trouverTous();
    }

    public Equipement obtenirParId(Long id) {
        return equipementDAO.trouverParId(id);
    }

    public void ajouter(String nom, String description) {
        valider(nom);

        Equipement equipement = new Equipement(
                nom.trim(),
                description == null ? "" : description.trim()
        );

        equipementDAO.ajouter(equipement);
    }

    public void modifier(Long id, String nom, String description) {
        if (id == null || equipementDAO.trouverParId(id) == null) {
            throw new IllegalArgumentException("Équipement introuvable.");
        }

        valider(nom);

        Equipement equipement = new Equipement(
                nom.trim(),
                description == null ? "" : description.trim()
        );

        equipement.setId(id);
        equipementDAO.modifier(equipement);
    }

    public void supprimer(Long id) {
        if (id == null || equipementDAO.trouverParId(id) == null) {
            throw new IllegalArgumentException("Équipement introuvable.");
        }

        equipementDAO.supprimer(id);
    }

    private void valider(String nom) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Le nom de l'équipement est obligatoire."
            );
        }
    }
}
