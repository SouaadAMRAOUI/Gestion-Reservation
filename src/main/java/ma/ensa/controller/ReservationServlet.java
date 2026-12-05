
package ma.ensa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensa.model.Reservation;
import ma.ensa.model.Utilisateur;
import ma.ensa.model.Salle;
import ma.ensa.service.ReservationService;
import ma.ensa.service.SalleService;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;

@WebServlet("/reservations")
public class ReservationServlet extends HttpServlet {

    private final ReservationService reservationService =
            new ReservationService();

    private final SalleService salleService =
            new SalleService();

    // Afficher le formulaire de réservation
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        request.setAttribute("salles", salleService.obtenirToutes());

        request.getRequestDispatcher(
                "/WEB-INF/views/reservations/formulaire.jsp"
        ).forward(request, response);
    }

    // Enregistrer une demande de réservation
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("utilisateur") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        try {
            Utilisateur utilisateur =
                    (Utilisateur) session.getAttribute("utilisateur");

            Long salleId = Long.parseLong(request.getParameter("salleId"));

            Salle salle = salleService.obtenirParId(salleId);

            if (salle == null) {
                throw new IllegalArgumentException("Salle introuvable.");
            }

            LocalDate date = LocalDate.parse(request.getParameter("date"));
            LocalTime heureDebut =
                    LocalTime.parse(request.getParameter("heureDebut"));
            LocalTime heureFin =
                    LocalTime.parse(request.getParameter("heureFin"));

            String motif = request.getParameter("motif");

            Reservation reservation = new Reservation(
                    date,
                    heureDebut,
                    heureFin,
                    motif,
                    utilisateur,
                    salle
            );

            reservationService.creerReservation(reservation);

            response.sendRedirect(
                    request.getContextPath() + "/mes-reservations?succes=1"
            );

        } catch (IllegalArgumentException e) {

            request.setAttribute("erreur", e.getMessage());
            request.setAttribute(
                    "salles",
                    salleService.obtenirToutes()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/formulaire.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            log("Erreur lors de la création de la réservation", e);

            request.setAttribute(
                    "erreur",
                    "Une erreur est survenue. Veuillez réessayer."
            );

            request.setAttribute(
                    "salles",
                    salleService.obtenirToutes()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/formulaire.jsp"
            ).forward(request, response);
        }
    }
}
