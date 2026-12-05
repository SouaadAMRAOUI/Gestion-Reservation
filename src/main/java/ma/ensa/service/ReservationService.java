
package ma.ensa.service;

import ma.ensa.dao.ReservationDAO;
import ma.ensa.dao.IndisponibiliteDAO;
import ma.ensa.enums.StatutReservation;
import ma.ensa.model.Reservation;
import ma.ensa.model.Utilisateur;

import java.time.LocalDate;
import java.util.List;

public class ReservationService {

    private final ReservationDAO reservationDAO = new ReservationDAO();
    private final IndisponibiliteDAO indisponibiliteDAO = new IndisponibiliteDAO();

    // Créer une nouvelle réservation
    public void creerReservation(Reservation reservation) {

        // 1. Vérifier les informations obligatoires
        if (reservation == null) {
            throw new IllegalArgumentException(
                    "Les informations de réservation sont obligatoires."
            );
        }

        if (reservation.getDate() == null
                || reservation.getHeureDebut() == null
                || reservation.getHeureFin() == null
                || reservation.getSalle() == null
                || reservation.getSalle().getId() == null
                || reservation.getUtilisateur() == null
                || reservation.getMotif() == null
                || reservation.getMotif().isBlank()) {

            throw new IllegalArgumentException(
                    "Veuillez remplir tous les champs obligatoires."
            );
        }

        // 2. Vérifier que la date n'est pas passée
        if (reservation.getDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "La date de réservation ne peut pas être passée."
            );
        }

        // 3. Vérifier les horaires
        if (!reservation.getHeureDebut().isBefore(
                reservation.getHeureFin())) {

            throw new IllegalArgumentException(
                    "L'heure de début doit être avant l'heure de fin."
            );
        }

        Long salleId = reservation.getSalle().getId();

        // 4. Vérifier les périodes d'indisponibilité
        boolean indisponible = indisponibiliteDAO.existeConflit(
                salleId,
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        );

        if (indisponible) {
            throw new IllegalArgumentException(
                    "Cette salle est indisponible pendant ce créneau."
            );
        }

        // 5. Vérifier les conflits de réservation
        boolean conflit = reservationDAO.existeConflit(
                salleId,
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        );

        if (conflit) {
            throw new IllegalArgumentException(
                    "Cette salle est déjà réservée pendant ce créneau."
            );
        }

        // 6. Enregistrer la réservation
        reservationDAO.ajouter(reservation);
    }

    // Récupérer les réservations d'un utilisateur
    public List<Reservation> obtenirParUtilisateur(Long utilisateurId) {

        if (utilisateurId == null) {
            throw new IllegalArgumentException(
                    "L'identifiant de l'utilisateur est obligatoire."
            );
        }

        return reservationDAO.trouverParUtilisateur(utilisateurId);
    }

    // Récupérer toutes les réservations pour l'administration
    public List<Reservation> obtenirToutes() {
        return reservationDAO.trouverToutes();
    }

    // Confirmer une réservation
    public void confirmerReservation(
            Long reservationId,
            Utilisateur administrateur) {

        if (reservationId == null || administrateur == null) {
            throw new IllegalArgumentException(
                    "Les informations de confirmation sont obligatoires."
            );
        }

        Reservation reservation =
                reservationDAO.trouverParId(reservationId);

        if (reservation == null) {
            throw new IllegalArgumentException(
                    "Réservation introuvable."
            );
        }

        if (reservation.getStatut() != StatutReservation.EN_ATTENTE) {
            throw new IllegalArgumentException(
                    "Cette réservation n'est plus en attente."
            );
        }

        // Vérifier les périodes d'indisponibilité
        boolean indisponible = indisponibiliteDAO.existeConflit(
                reservation.getSalle().getId(),
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin()
        );

        if (indisponible) {
            throw new IllegalArgumentException(
                    "Impossible de confirmer : cette salle est indisponible "
                            + "pendant ce créneau."
            );
        }

        // Vérifier les conflits avec les réservations confirmées
        boolean conflit = reservationDAO.existeConflitPourConfirmation(
                reservation.getSalle().getId(),
                reservation.getDate(),
                reservation.getHeureDebut(),
                reservation.getHeureFin(),
                reservation.getId()
        );

        if (conflit) {
            throw new IllegalArgumentException(
                    "Impossible de confirmer : cette salle possède déjà "
                            + "une réservation confirmée sur ce créneau."
            );
        }

        reservation.setStatut(StatutReservation.CONFIRMEE);
        reservation.setAdministrateur(administrateur);

        reservationDAO.modifier(reservation);
    }

    // Refuser une réservation
    public void refuserReservation(
            Long reservationId,
            Utilisateur administrateur,
            String motifRefus) {

        Reservation reservation =
                reservationDAO.trouverParId(reservationId);

        if (reservation == null) {
            throw new IllegalArgumentException(
                    "Réservation introuvable."
            );
        }

        if (reservation.getStatut() != StatutReservation.EN_ATTENTE) {
            throw new IllegalArgumentException(
                    "Cette réservation n'est plus en attente."
            );
        }

        if (motifRefus == null || motifRefus.isBlank()) {
            throw new IllegalArgumentException(
                    "Le motif du refus est obligatoire."
            );
        }

        reservation.setStatut(StatutReservation.REFUSEE);
        reservation.setMotifRefus(motifRefus);
        reservation.setAdministrateur(administrateur);

        reservationDAO.modifier(reservation);
    }
}
