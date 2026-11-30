
package ma.ensa.conx;

import ma.ensa.dao.BatimentDAO;
import ma.ensa.model.Batiment;

import java.sql.SQLException;
import java.util.List;

public class TestBatimentDAO {

  /*  public static void main(String[] args) {

        BatimentDAO dao = new BatimentDAO();

        try {
            // READ : Récupérer les bâtiments
            List<Batiment> batiments = dao.trouverTous();

            if (batiments.isEmpty()) {
                System.out.println("Aucun bâtiment à tester.");
                return;
            }

            // Récupérer le premier bâtiment
            Batiment b = batiments.get(0);

            // UPDATE : Modifier le bâtiment
            b.setNom("Bâtiment A Modifié");
            dao.modifier(b);

            System.out.println("Bâtiment modifié avec succès !");

            // Vérifier la modification
            Batiment resultat = dao.trouverParId(b.getId());

            System.out.println("Nouveau nom : " + resultat.getNom());

            // DELETE : Supprimer le bâtiment
            dao.supprimer(b.getId());

            System.out.println("Bâtiment supprimé avec succès !");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }*/
}
