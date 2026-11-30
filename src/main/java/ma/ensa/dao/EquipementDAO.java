
package ma.ensa.dao;

import ma.ensa.model.Equipement;
import ma.ensa.conx.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipementDAO {

    // CREATE : Ajouter un équipement
    public void ajouter(Equipement equipement) throws SQLException {

        String sql = "INSERT INTO equipements (nom, description) VALUES (?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, equipement.getNom());
            ps.setString(2, equipement.getDescription());

            ps.executeUpdate();
        }
    }

    // READ : Afficher tous les équipements
    public List<Equipement> trouverTous() throws SQLException {

        List<Equipement> equipements = new ArrayList<>();

        String sql = "SELECT * FROM equipements";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Equipement e = new Equipement();

                e.setId(rs.getLong("id"));
                e.setNom(rs.getString("nom"));
                e.setDescription(rs.getString("description"));

                equipements.add(e);
            }
        }

        return equipements;
    }

    // READ : Rechercher un équipement par ID
    public Equipement trouverParId(Long id) throws SQLException {

        String sql = "SELECT * FROM equipements WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Equipement e = new Equipement();

                    e.setId(rs.getLong("id"));
                    e.setNom(rs.getString("nom"));
                    e.setDescription(rs.getString("description"));

                    return e;
                }
            }
        }

        return null;
    }

    // UPDATE : Modifier un équipement
    public void modifier(Equipement equipement) throws SQLException {

        String sql = "UPDATE equipements SET nom = ?, description = ? WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, equipement.getNom());
            ps.setString(2, equipement.getDescription());
            ps.setLong(3, equipement.getId());

            ps.executeUpdate();
        }
    }

    // DELETE : Supprimer un équipement
    public void supprimer(Long id) throws SQLException {

        String sql = "DELETE FROM equipements WHERE id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setLong(1, id);
            ps.executeUpdate();
        }
    }
}
