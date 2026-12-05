
package ma.ensa.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import ma.ensa.model.Utilisateur;
import ma.ensa.service.ReservationService;

import java.io.IOException;

@WebServlet("/admin/reservations")
public class AdminReservationServlet extends HttpServlet {

    private final ReservationService reservationService =
            new ReservationService();

    // Vérifier que l'administrateur est connecté
    private boolean verifierAdmin(HttpServletRequest request,
                                  HttpServletResponse response)
            throws IOException {

        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("admin") == null) {
            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return false;
        }

        return true;
    }

    // Afficher toutes les réservations
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) {
            return;
        }

        try {
            request.setAttribute(
                    "reservations",
                    reservationService.obtenirToutes()
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/adminListe.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            log("Erreur lors du chargement des réservations", e);

            request.setAttribute(
                    "erreur",
                    "Impossible de charger les réservations."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/adminListe.jsp"
            ).forward(request, response);
        }
    }

    // Confirmer ou refuser une réservation
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        if (!verifierAdmin(request, response)) {
            return;
        }

        try {
            Utilisateur administrateur =
                    (Utilisateur) request.getSession(false)
                            .getAttribute("admin");

            Long reservationId = Long.parseLong(
                    request.getParameter("reservationId")
            );

            String action = request.getParameter("action");

            if ("confirmer".equals(action)) {

                reservationService.confirmerReservation(
                        reservationId,
                        administrateur
                );

            } else if ("refuser".equals(action)) {

                String motifRefus = request.getParameter("motifRefus");

                reservationService.refuserReservation(
                        reservationId,
                        administrateur,
                        motifRefus
                );

            } else {
                throw new IllegalArgumentException(
                        "Action inconnue."
                );
            }

            response.sendRedirect(
                    request.getContextPath() + "/admin/reservations?succes=1"
            );

        } catch (Exception e) {
            log("Erreur lors du traitement de la réservation", e);

            request.setAttribute("erreur", e.getMessage());

            try {
                request.setAttribute(
                        "reservations",
                        reservationService.obtenirToutes()
                );
            } catch (Exception ex) {
                log("Erreur lors du rechargement des réservations", ex);
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/adminListe.jsp"
            ).forward(request, response);
        }
    }
}
