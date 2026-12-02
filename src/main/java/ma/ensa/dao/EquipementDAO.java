
package ma.ensa.dao;

import ma.ensa.model.Equipement;
import ma.ensa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class EquipementDAO {

    // Ajouter
    public void ajouter(Equipement equipement) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(equipement);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de l'ajout de l'équipement.", e);
        }
    }

    // Afficher tous les équipements
    public List<Equipement> trouverTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Equipement e ORDER BY e.id DESC",
                    Equipement.class
            ).list();
        }
    }

    // Rechercher par ID
    public Equipement trouverParId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Equipement.class, id);
        }
    }

    // Modifier
    public void modifier(Equipement equipement) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(equipement);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de la modification de l'équipement.", e);
        }
    }

    // Supprimer
    public void supprimer(Long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Equipement equipement = session.find(Equipement.class, id);

            if (equipement != null) {
                session.remove(equipement);
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de la suppression de l'équipement.", e);
        }
    }
}
