
package ma.ensa.dao;

import ma.ensa.enums.StatutReservation;
import ma.ensa.model.Salle;
import ma.ensa.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.time.LocalTime;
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

    //la recherche


    public List<Salle> rechercherSalles(
            Integer capacite,
            Long batimentId,
            Long equipementId,
            LocalDate date,
            LocalTime heureDebut,
            LocalTime heureFin) {

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            StringBuilder hql = new StringBuilder(
                    "SELECT DISTINCT s FROM Salle s " +
                            "JOIN FETCH s.batiment " +
                            "WHERE 1=1 "
            );

            // Filtre par capacité minimale
            if (capacite != null) {
                hql.append("AND s.capacite >= :capacite ");
            }

            // Filtre par bâtiment
            if (batimentId != null) {
                hql.append("AND s.batiment.id = :batimentId ");
            }

            // Filtre par équipement
            if (equipementId != null) {
                hql.append(
                        "AND EXISTS (" +
                                "SELECT se.id FROM SalleEquipement se " +
                                "WHERE se.salle.id = s.id " +
                                "AND se.equipement.id = :equipementId) "
                );
            }

            // Filtre par disponibilité
            boolean verifierDisponibilite =
                    date != null && heureDebut != null && heureFin != null;

            if (verifierDisponibilite) {

                hql.append(
                        "AND NOT EXISTS (" +
                                "SELECT r.id FROM Reservation r " +
                                "WHERE r.salle.id = s.id " +
                                "AND r.date = :date " +
                                "AND r.statut IN (:enAttente, :confirmee) " +
                                "AND :heureDebut < r.heureFin " +
                                "AND :heureFin > r.heureDebut) "
                );

                hql.append(
                        "AND NOT EXISTS (" +
                                "SELECT i.id FROM Indisponibilite i " +
                                "WHERE i.salle.id = s.id " +
                                "AND i.date = :date " +
                                "AND :heureDebut < i.heureFin " +
                                "AND :heureFin > i.heureDebut) "
                );
            }

            hql.append("ORDER BY s.id DESC");

            var query = session.createQuery(hql.toString(), Salle.class);

            if (capacite != null) {
                query.setParameter("capacite", capacite);
            }

            if (batimentId != null) {
                query.setParameter("batimentId", batimentId);
            }

            if (equipementId != null) {
                query.setParameter("equipementId", equipementId);
            }

            if (verifierDisponibilite) {
                query.setParameter("date", date);
                query.setParameter("heureDebut", heureDebut);
                query.setParameter("heureFin", heureFin);
                query.setParameter(
                        "enAttente", StatutReservation.EN_ATTENTE);
                query.setParameter(
                        "confirmee", StatutReservation.CONFIRMEE);
            }

            return query.getResultList();

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors de la recherche des salles.", e);
        }
    }

}
