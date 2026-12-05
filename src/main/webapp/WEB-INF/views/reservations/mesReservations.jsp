
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Mes réservations - ENSA Agadir</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <h3>Mes réservations</h3>
        <a href="${pageContext.request.contextPath}/reservations"
           class="btn btn-success">
            Nouvelle réservation
        </a>
    </div>

    <c:if test="${not empty messageSucces}">
        <div class="alert alert-success">${messageSucces}</div>
    </c:if>

    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-body">

            <c:choose>
                <c:when test="${empty reservations}">
                    <div class="text-center py-5">
                        <h5>Aucune réservation pour le moment.</h5>
                        <p class="text-muted">
                            Vos demandes de réservation apparaîtront ici.
                        </p>
                    </div>
                </c:when>

                <c:otherwise>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-success">
                            <tr>
                                <th>Salle</th>
                                <th>Date</th>
                                <th>Début</th>
                                <th>Fin</th>
                                <th>Motif</th>
                                <th>Statut</th>
                            </tr>
                            </thead>

                            <tbody>
                            <c:forEach var="r" items="${reservations}">
                                <tr>
                                    <td>${r.salle.nom}</td>
                                    <td>${r.date}</td>
                                    <td>${r.heureDebut}</td>
                                    <td>${r.heureFin}</td>
                                    <td>${r.motif}</td>
                                    <td>
                                        <c:choose>
                                            <c:when test="${r.statut == 'EN_ATTENTE'}">
                                                <span class="badge bg-warning text-dark">
                                                    En attente
                                                </span>
                                            </c:when>

                                            <c:when test="${r.statut == 'CONFIRMEE'}">
                                                <span class="badge bg-success">
                                                    Confirmée
                                                </span>
                                            </c:when>

                                            <c:when test="${r.statut == 'REFUSEE'}">
                                                <span class="badge bg-danger">
                                                    Refusée
                                                </span>
                                            </c:when>

                                            <c:when test="${r.statut == 'ANNULEE'}">
                                                <span class="badge bg-secondary">
                                                    Annulée
                                                </span>
                                            </c:when>
                                        </c:choose>
                                    </td>
                                </tr>
                            </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:otherwise>
            </c:choose>

        </div>
    </div>

    <div class="mt-4">
        <a href="${pageContext.request.contextPath}/accueilUtilisateur"
           class="btn btn-outline-secondary">
            Retour à l'accueil
        </a>
    </div>

</div>

</body>
</html>
