
package ma.ensa.dao;

import ma.ensa.model.Reservation;
import ma.ensa.enums.StatutReservation;
import ma.ensa.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class ReservationDAO {

    // Ajouter une réservation
    public void ajouter(Reservation reservation) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.persist(reservation);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Erreur lors de l'ajout de la réservation.", e
            );
        }
    }

    // Récupérer toutes les réservations
    public List<Reservation> trouverToutes() {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT r FROM Reservation r " +
                            "JOIN FETCH r.utilisateur " +
                            "JOIN FETCH r.salle s " +
                            "JOIN FETCH s.batiment " +
                            "ORDER BY r.dateCreation DESC",
                    Reservation.class
            ).list();
        }
    }

    // Récupérer les réservations d'un utilisateur
    public List<Reservation> trouverParUtilisateur(Long utilisateurId) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT r FROM Reservation r " +
                                    "JOIN FETCH r.salle s " +
                                    "JOIN FETCH s.batiment " +
                                    "WHERE r.utilisateur.id = :utilisateurId " +
                                    "ORDER BY r.dateCreation DESC",
                            Reservation.class
                    )
                    .setParameter("utilisateurId", utilisateurId)
                    .list();
        }
    }

    // Rechercher une réservation par son ID
    public Reservation trouverParId(Long id) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "SELECT r FROM Reservation r " +
                                    "JOIN FETCH r.utilisateur " +
                                    "JOIN FETCH r.salle " +
                                    "WHERE r.id = :id",
                            Reservation.class
                    )
                    .setParameter("id", id)
                    .uniqueResult();
        }
    }

    // Vérifier si une salle possède déjà une réservation
    // qui chevauche le créneau demandé.
    public boolean existeConflit(
            Long salleId,
            LocalDate date,
            LocalTime heureDebut,
            LocalTime heureFin) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            Long nombre = session.createQuery(
                            "SELECT COUNT(r) FROM Reservation r " +
                                    "WHERE r.salle.id = :salleId " +
                                    "AND r.date = :date " +
                                    "AND r.statut IN (:statuts) " +
                                    "AND :heureDebut < r.heureFin " +
                                    "AND :heureFin > r.heureDebut",
                            Long.class
                    )
                    .setParameter("salleId", salleId)
                    .setParameter("date", date)
                    .setParameter("statuts", List.of(
                            StatutReservation.EN_ATTENTE,
                            StatutReservation.CONFIRMEE
                    ))
                    .setParameter("heureDebut", heureDebut)
                    .setParameter("heureFin", heureFin)
                    .uniqueResult();

            return nombre != null && nombre > 0;
        }
    }

    // Modifier une réservation
    public void modifier(Reservation reservation) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            session.merge(reservation);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
            }

            throw new RuntimeException(
                    "Erreur lors de la modification de la réservation.", e
            );
        }
    }

    // Vérifier les conflits en excluant une réservation précise
    public boolean existeConflitPourConfirmation(
            Long salleId,
            java.time.LocalDate date,
            java.time.LocalTime heureDebut,
            java.time.LocalTime heureFin,
            Long reservationId) {

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {

            Long nombre = session.createQuery(
                            "SELECT COUNT(r) FROM Reservation r " +
                                    "WHERE r.salle.id = :salleId " +
                                    "AND r.date = :date " +
                                    "AND r.id <> :reservationId " +
                                    "AND r.statut = :statut " +
                                    "AND :heureDebut < r.heureFin " +
                                    "AND :heureFin > r.heureDebut",
                            Long.class
                    )
                    .setParameter("salleId", salleId)
                    .setParameter("date", date)
                    .setParameter("reservationId", reservationId)
                    .setParameter("statut", StatutReservation.CONFIRMEE)
                    .setParameter("heureDebut", heureDebut)
                    .setParameter("heureFin", heureFin)
                    .getSingleResult();

            return nombre > 0;
        }
    }
}
