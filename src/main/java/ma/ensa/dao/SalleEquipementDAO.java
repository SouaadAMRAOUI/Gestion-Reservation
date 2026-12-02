
package ma.ensa.dao;

import ma.ensa.model.Salle;
import ma.ensa.model.Equipement;
import ma.ensa.model.SalleEquipement;
import ma.ensa.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class SalleEquipementDAO {

    // Afficher les équipements associés à une salle
    public List<SalleEquipement> trouverParSalle(Long salleId) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                    "SELECT se FROM SalleEquipement se " +
                            "JOIN FETCH se.equipement " +
                            "WHERE se.salle.id = :salleId ORDER BY se.id",
                    SalleEquipement.class
            ).setParameter("salleId", salleId).list();
        }
    }

    // Vérifier si un équipement est déjà associé à une salle
    public SalleEquipement trouverAssociation(Long salleId,
                                              Long equipementId) {
        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            return session.createQuery(
                            "FROM SalleEquipement se " +
                                    "WHERE se.salle.id = :salleId " +
                                    "AND se.equipement.id = :equipementId",
                            SalleEquipement.class
                    ).setParameter("salleId", salleId)
                    .setParameter("equipementId", equipementId)
                    .uniqueResult();
        }
    }

    // Ajouter ou modifier une association
    public void enregistrer(Long salleId, Long equipementId,
                            int quantite) {

        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            Salle salle = session.find(Salle.class, salleId);
            Equipement equipement =
                    session.find(Equipement.class, equipementId);

            if (salle == null || equipement == null) {
                throw new IllegalArgumentException(
                        "Salle ou équipement introuvable.");
            }

            SalleEquipement association = session.createQuery(
                            "FROM SalleEquipement se " +
                                    "WHERE se.salle.id = :salleId " +
                                    "AND se.equipement.id = :equipementId",
                            SalleEquipement.class
                    ).setParameter("salleId", salleId)
                    .setParameter("equipementId", equipementId)
                    .uniqueResult();

            if (association == null) {
                association = new SalleEquipement();
                association.setSalle(salle);
                association.setEquipement(equipement);
            }

            association.setQuantite(quantite);

            if (association.getId() == null) {
                session.persist(association);
            } else {
                session.merge(association);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException(
                    "Erreur lors de l'enregistrement de l'association.", e);
        }
    }

    // Supprimer une association
    public void supprimer(Long id) {
        Transaction transaction = null;

        try (Session session =
                     HibernateUtil.getSessionFactory().openSession()) {

            transaction = session.beginTransaction();

            SalleEquipement association =
                    session.find(SalleEquipement.class, id);

            if (association != null) {
                session.remove(association);
            }

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            throw new RuntimeException(
                    "Erreur lors de la suppression de l'association.", e);
        }
    }
}
