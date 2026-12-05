
package ma.ensa.dao;

import ma.ensa.model.Indisponibilite;
import ma.ensa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class IndisponibiliteDAO {

    // Ajouter une indisponibilité
    public void ajouter(Indisponibilite indisponibilite) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();
            session.persist(indisponibilite);
            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(
                    "Erreur lors de l'ajout de l'indisponibilité.", e
            );
        }
    }

    // Récupérer toutes les indisponibilités
    public List<Indisponibilite> trouverToutes() {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT i FROM Indisponibilite i " +
                            "JOIN FETCH i.salle s " +
                            "JOIN FETCH s.batiment " +
                            "ORDER BY i.date DESC, i.heureDebut ASC",
                    Indisponibilite.class
            ).getResultList();
        }
    }

    // Supprimer une indisponibilité
    public void supprimer(Long id) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Indisponibilite indisponibilite =
                    session.get(Indisponibilite.class, id);

            if (indisponibilite != null) {
                session.remove(indisponibilite);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw new RuntimeException(
                    "Erreur lors de la suppression de l'indisponibilité.", e
            );
        }
    }

    // Vérifier si une salle est indisponible pendant un créneau
    public boolean existeConflit(
            Long salleId,
            LocalDate date,
            LocalTime heureDebut,
            LocalTime heureFin) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            Long nombre = session.createQuery(
                            "SELECT COUNT(i) FROM Indisponibilite i " +
                                    "WHERE i.salle.id = :salleId " +
                                    "AND i.date = :date " +
                                    "AND :heureDebut < i.heureFin " +
                                    "AND :heureFin > i.heureDebut",
                            Long.class
                    )
                    .setParameter("salleId", salleId)
                    .setParameter("date", date)
                    .setParameter("heureDebut", heureDebut)
                    .setParameter("heureFin", heureFin)
                    .getSingleResult();

            return nombre > 0;
        }
    }
}
