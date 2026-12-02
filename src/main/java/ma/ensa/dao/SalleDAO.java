
package ma.ensa.dao;

import ma.ensa.model.Salle;
import ma.ensa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SalleDAO {

    // Ajouter une salle
    public void ajouter(Salle salle) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(salle);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(
                    "Erreur lors de l'ajout de la salle.", e);
        }
    }

    // Afficher toutes les salles avec leur bâtiment
    public List<Salle> trouverTous() {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT s FROM Salle s JOIN FETCH s.batiment ORDER BY s.id DESC",
                    Salle.class
            ).list();
        }
    }

    // Rechercher une salle par son ID
    public Salle trouverParId(Long id) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT s FROM Salle s JOIN FETCH s.batiment WHERE s.id = :id",
                            Salle.class
                    ).setParameter("id", id)
                    .uniqueResult();
        }
    }

    // Modifier une salle
    public void modifier(Salle salle) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.merge(salle);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(
                    "Erreur lors de la modification de la salle.", e);
        }
    }

    // Supprimer une salle
    public void supprimer(Long id) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Salle salle = session.find(Salle.class, id);

            if (salle != null) {
                session.remove(salle);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(
                    "Erreur lors de la suppression de la salle.", e);
        }
    }
}
