
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Nouvelle réservation - ENSA Agadir</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container py-5">

    <div class="card shadow-sm mx-auto" style="max-width: 700px;">
        <div class="card-header bg-success text-white">
            <h4 class="mb-0">Demander une réservation</h4>
        </div>

        <div class="card-body">

            <c:if test="${not empty erreur}">
                <div class="alert alert-danger">${erreur}</div>
            </c:if>

            <form method="post"
                  action="${pageContext.request.contextPath}/reservations">

                <div class="mb-3">
                    <label class="form-label">Salle</label>
                    <select name="salleId" class="form-select" required>
                        <option value="">Choisir une salle</option>
                        <c:forEach var="salle" items="${salles}">
                            <option value="${salle.id}">
                                ${salle.nom} -
                                ${salle.type} -
                                Capacité : ${salle.capacite}
                            </option>
                        </c:forEach>
                    </select>
                </div>

                <div class="mb-3">
                    <label class="form-label">Date</label>
                    <input type="date" name="date"
                           class="form-control" required>
                </div>

                <div class="row">
                    <div class="col-md-6 mb-3">
                        <label class="form-label">Heure de début</label>
                        <input type="time" name="heureDebut"
                               class="form-control" required>
                    </div>

                    <div class="col-md-6 mb-3">
                        <label class="form-label">Heure de fin</label>
                        <input type="time" name="heureFin"
                               class="form-control" required>
                    </div>
                </div>

                <div class="mb-3">
                    <label class="form-label">Motif de réservation</label>
                    <textarea name="motif" class="form-control"
                              rows="3" required
                              placeholder="Exemple : Séance de TP Java"></textarea>
                </div>

                <div class="d-flex justify-content-between">
                    <a href="${pageContext.request.contextPath}/accueilUtilisateur"
                       class="btn btn-secondary">
                        Retour
                    </a>

                    <button type="submit" class="btn btn-success">
                        Envoyer la demande
                    </button>
                </div>

            </form>
        </div>
    </div>

</div>

</body>
</html>
