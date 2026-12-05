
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

@WebServlet("/mes-reservations")
public class MesReservationsServlet extends HttpServlet {

    private final ReservationService reservationService =
            new ReservationService();

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null
                || session.getAttribute("utilisateur") == null) {

            response.sendRedirect(
                    request.getContextPath() + "/login"
            );
            return;
        }

        try {
            Utilisateur utilisateur =
                    (Utilisateur) session.getAttribute("utilisateur");

            request.setAttribute(
                    "reservations",
                    reservationService.obtenirParUtilisateur(
                            utilisateur.getId()
                    )
            );

            if ("1".equals(request.getParameter("succes"))) {
                request.setAttribute(
                        "messageSucces",
                        "Votre demande de réservation a été envoyée avec succès."
                );
            }

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/mesReservations.jsp"
            ).forward(request, response);

        } catch (Exception e) {
            log("Erreur lors de l'affichage des réservations", e);

            request.setAttribute(
                    "erreur",
                    "Impossible de charger vos réservations."
            );

            request.getRequestDispatcher(
                    "/WEB-INF/views/reservations/mesReservations.jsp"
            ).forward(request, response);
        }
    }
}
