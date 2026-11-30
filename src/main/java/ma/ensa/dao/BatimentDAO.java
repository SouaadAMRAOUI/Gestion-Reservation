
package ma.ensa.dao;

import ma.ensa.model.Batiment;
import ma.ensa.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class BatimentDAO {

    // CREATE : Ajouter un bâtiment
    public void ajouter(Batiment batiment) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(batiment);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // READ : Afficher tous les bâtiments
    public List<Batiment> trouverTous() {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.createQuery(
                    "FROM Batiment", Batiment.class
            ).list();
        }
    }

    // READ : Rechercher un bâtiment par ID
    public Batiment trouverParId(Long id) {

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            return session.find(Batiment.class, id);
        }
    }

    // UPDATE : Modifier un bâtiment
    public void modifier(Batiment batiment) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(batiment);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }

    // DELETE : Supprimer un bâtiment
    public void supprimer(Long id) {

        Transaction transaction = null;

        try (Session session = HibernateUtil
                .getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Batiment batiment = session.find(Batiment.class, id);

            if (batiment != null) {
                session.remove(batiment);
            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();
        }
    }
}
