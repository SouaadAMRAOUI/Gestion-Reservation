
package ma.ensa.dao;

import ma.ensa.model.SalleEquipement;
import ma.ensa.model.Salle;
import ma.ensa.model.Equipement;
import ma.ensa.conx.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SalleEquipementDAO {

    // CREATE : Associer un équipement à une salle
    public void ajouter(SalleEquipement se) throws SQLException {

        String sql = "INSERT INTO salle_equipements (salle_id, equipement_id, quantite) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, se.getSalle().getId());
            ps.setLong(2, se.getEquipement().getId());
            ps.setInt(3, se.getQuantite());

            ps.executeUpdate();
        }
    }

    // READ : Afficher les équipements d'une salle
    public List<SalleEquipement> trouverParSalle(Long salleId) throws SQLException {

        List<SalleEquipement> liste = new ArrayList<>();

        String sql = "SELECT se.quantite, s.id AS salle_id, s.nom AS salle_nom, " +
                "e.id AS equipement_id, e.nom AS equipement_nom, e.description " +
                "FROM salle_equipements se " +
                "JOIN salles s ON se.salle_id = s.id " +
                "JOIN equipements e ON se.equipement_id = e.id " +
                "WHERE se.salle_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, salleId);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Salle salle = new Salle();
                    salle.setId(rs.getLong("salle_id"));
                    salle.setNom(rs.getString("salle_nom"));

                    Equipement equipement = new Equipement();
                    equipement.setId(rs.getLong("equipement_id"));
                    equipement.setNom(rs.getString("equipement_nom"));
                    equipement.setDescription(rs.getString("description"));

                    SalleEquipement se = new SalleEquipement();
                    se.setSalle(salle);
                    se.setEquipement(equipement);
                    se.setQuantite(rs.getInt("quantite"));

                    liste.add(se);
                }
            }
        }

        return liste;
    }

    // UPDATE : Modifier la quantité d'un équipement dans une salle
    public void modifier(SalleEquipement se) throws SQLException {

        String sql = "UPDATE salle_equipements SET quantite = ? " +
                "WHERE salle_id = ? AND equipement_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, se.getQuantite());
            ps.setLong(2, se.getSalle().getId());
            ps.setLong(3, se.getEquipement().getId());

            ps.executeUpdate();
        }
    }

    // DELETE : Supprimer un équipement d'une salle
    public void supprimer(Long salleId, Long equipementId) throws SQLException {

        String sql = "DELETE FROM salle_equipements " +
                "WHERE salle_id = ? AND equipement_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, salleId);
            ps.setLong(2, equipementId);

            ps.executeUpdate();
        }
    }
}
