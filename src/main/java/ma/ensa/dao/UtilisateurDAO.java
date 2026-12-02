
package ma.ensa.dao;

import ma.ensa.model.Utilisateur;
import ma.ensa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class UtilisateurDAO {

    // Ajouter un utilisateur
    public void ajouter(Utilisateur utilisateur) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(utilisateur);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de l'ajout de l'utilisateur", e);
        }
    }

    // Afficher tous les utilisateurs
    public List<Utilisateur> trouverTous() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                    "FROM Utilisateur ORDER BY id DESC",
                    Utilisateur.class
            ).list();
        }
    }

    // Rechercher par ID
    public Utilisateur trouverParId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.find(Utilisateur.class, id);
        }
    }

    // Rechercher par email
    public Utilisateur trouverParEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM Utilisateur WHERE email = :email",
                            Utilisateur.class
                    )
                    .setParameter("email", email)
                    .uniqueResult();
        }
    }

    // Modifier un utilisateur
    public void modifier(Utilisateur utilisateur) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(utilisateur);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de la modification", e);
        }
    }

    // Supprimer un utilisateur
    public void supprimer(Long id) {
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            Utilisateur utilisateur = session.find(Utilisateur.class, id);

            if (utilisateur != null) {
                session.remove(utilisateur);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException("Erreur lors de la suppression", e);
        }
    }
}
