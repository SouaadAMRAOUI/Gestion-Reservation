
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion des réservations - ENSA Agadir</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h3>Gestion des réservations</h3>
            <p class="text-muted mb-0">
                Consulter et traiter les demandes des utilisateurs.
            </p>
        </div>
    </div>

    <c:if test="${param.succes == '1'}">
        <div class="alert alert-success">
            La demande a été traitée avec succès.
        </div>
    </c:if>

    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">${erreur}</div>
    </c:if>

    <div class="card shadow-sm">
        <div class="card-body">

            <c:choose>
                <c:when test="${empty reservations}">
                    <div class="text-center py-5">
                        <h5>Aucune demande de réservation.</h5>
                        <p class="text-muted">
                            Les nouvelles demandes apparaîtront ici.
                        </p>
                    </div>
                </c:when>

                <c:otherwise>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">

                            <thead class="table-success">
                            <tr>
                                <th>Utilisateur</th>
                                <th>Salle</th>
                                <th>Date</th>
                                <th>Début</th>
                                <th>Fin</th>
                                <th>Motif</th>
                                <th>Statut</th>
                                <th>Actions</th>
                            </tr>
                            </thead>

                            <tbody>
                            <c:forEach var="r" items="${reservations}">
                                <tr>
                                    <td>
                                        ${r.utilisateur.prenom}
                                        ${r.utilisateur.nom}
                                    </td>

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

                                    <td>
                                        <c:if test="${r.statut == 'EN_ATTENTE'}">

                                            <div class="d-flex flex-column gap-2">

                                                <!-- Confirmer -->
                                                <form method="post"
                                                      action="${pageContext.request.contextPath}/admin/reservations">

                                                    <input type="hidden"
                                                           name="reservationId"
                                                           value="${r.id}">

                                                    <input type="hidden"
                                                           name="action"
                                                           value="confirmer">

                                                    <button type="submit"
                                                            class="btn btn-sm btn-success w-100">
                                                        Confirmer
                                                    </button>
                                                </form>

                                                <!-- Refuser -->
                                                <form method="post"
                                                      action="${pageContext.request.contextPath}/admin/reservations">

                                                    <input type="hidden"
                                                           name="reservationId"
                                                           value="${r.id}">

                                                    <input type="hidden"
                                                           name="action"
                                                           value="refuser">

                                                    <input type="text"
                                                           name="motifRefus"
                                                           class="form-control form-control-sm mb-1"
                                                           placeholder="Motif du refus"
                                                           required>

                                                    <button type="submit"
                                                            class="btn btn-sm btn-danger w-100">
                                                        Refuser
                                                    </button>
                                                </form>

                                            </div>
                                        </c:if>

                                        <c:if test="${r.statut == 'REFUSEE'}">
                                            <small class="text-danger">
                                                ${r.motifRefus}
                                            </small>
                                        </c:if>

                                        <c:if test="${r.statut == 'CONFIRMEE'}">
                                            <span class="text-success">
                                                Traitée
                                            </span>
                                        </c:if>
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

    <div class="mt-3">
        <a href="${pageContext.request.contextPath}/utilisateurs"
           class="btn btn-outline-secondary">
            Retour au tableau de bord
        </a>
    </div>

</div>

</body>
</html>
