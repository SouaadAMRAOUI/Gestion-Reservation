
package ma.ensa.service;

import ma.ensa.dao.SalleDAO;
import ma.ensa.dao.EquipementDAO;
import ma.ensa.dao.SalleEquipementDAO;
import ma.ensa.model.SalleEquipement;

import java.util.List;

public class SalleEquipementService {

    private final SalleEquipementDAO associationDAO =
            new SalleEquipementDAO();

    private final SalleDAO salleDAO = new SalleDAO();
    private final EquipementDAO equipementDAO = new EquipementDAO();

    public List<SalleEquipement> obtenirParSalle(Long salleId) {

        if (salleId == null || salleDAO.trouverParId(salleId) == null) {
            throw new IllegalArgumentException("Salle introuvable.");
        }

        return associationDAO.trouverParSalle(salleId);
    }

    public void enregistrer(Long salleId, Long equipementId,
                            int quantite) {

        if (salleId == null || salleDAO.trouverParId(salleId) == null) {
            throw new IllegalArgumentException("Salle introuvable.");
        }

        if (equipementId == null ||
                equipementDAO.trouverParId(equipementId) == null) {
            throw new IllegalArgumentException("Équipement introuvable.");
        }

        if (quantite <= 0) {
            throw new IllegalArgumentException(
                    "La quantité doit être supérieure à zéro.");
        }

        associationDAO.enregistrer(salleId, equipementId, quantite);
    }

    public void supprimer(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("Identifiant invalide.");
        }

        associationDAO.supprimer(id);
    }
}
