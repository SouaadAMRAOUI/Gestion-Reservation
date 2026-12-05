
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Gestion des indisponibilités</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body>

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container-fluid px-4 py-4">

    <div class="mb-4">
        <h2 class="page-title">Gestion des indisponibilités</h2>
        <p class="text-muted">
            Gérez les périodes pendant lesquelles les salles ne peuvent pas être réservées.
        </p>
    </div>

    <!-- Messages -->
    <c:if test="${param.succes == '1'}">
        <div class="alert alert-success">
            Opération effectuée avec succès.
        </div>
    </c:if>

    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">
            <c:out value="${erreur}"/>
        </div>
    </c:if>

    <!-- Formulaire d'ajout -->
    <div class="card main-card mb-4">
        <div class="card-header bg-white py-3">
            <h5 class="mb-0">Ajouter une indisponibilité</h5>
        </div>

        <div class="card-body">

            <form action="${pageContext.request.contextPath}/admin/indisponibilites"
                  method="post">

                <input type="hidden" name="action" value="ajouter">

                <div class="row g-3">

                    <div class="col-md-6">
                        <label class="form-label">Salle</label>
                        <select name="salleId" class="form-select" required>
                            <option value="">-- Choisir une salle --</option>

                            <c:forEach var="salle" items="${salles}">
                                <option value="${salle.id}">
                                    <c:out value="${salle.nom}"/>
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Date</label>
                        <input type="date" name="date"
                               class="form-control" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Heure de début</label>
                        <input type="time" name="heureDebut"
                               class="form-control" required>
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Heure de fin</label>
                        <input type="time" name="heureFin"
                               class="form-control" required>
                    </div>

                    <div class="col-12">
                        <label class="form-label">Motif</label>
                        <input type="text" name="motif"
                               class="form-control"
                               maxlength="255"
                               placeholder="Exemple : Maintenance de la salle"
                               required>
                    </div>

                    <div class="col-12">
                        <button type="submit" class="btn btn-green">
                            Ajouter l'indisponibilité
                        </button>
                    </div>

                </div>
            </form>

        </div>
    </div>

    <!-- Liste des indisponibilités -->
    <div class="card main-card">
        <div class="card-header bg-white py-3">
            <h5 class="mb-0">Liste des indisponibilités</h5>
        </div>

        <div class="card-body">

            <div class="table-responsive">
                <table class="table table-hover align-middle">

                    <thead>
                    <tr>
                        <th>Salle</th>
                        <th>Date</th>
                        <th>Heure de début</th>
                        <th>Heure de fin</th>
                        <th>Motif</th>
                        <th>Action</th>
                    </tr>
                    </thead>

                    <tbody>

                    <c:forEach var="ind" items="${indisponibilites}">
                        <tr>
                            <td>
                                <c:out value="${ind.salle.nom}"/>
                            </td>

                            <td>${ind.date}</td>

                            <td>${ind.heureDebut}</td>

                            <td>${ind.heureFin}</td>

                            <td>
                                <c:out value="${ind.motif}"/>
                            </td>

                            <td>
                                <form action="${pageContext.request.contextPath}/admin/indisponibilites"
                                      method="post"
                                      onsubmit="return confirm('Voulez-vous vraiment supprimer cette indisponibilité ?');">

                                    <input type="hidden" name="action"
                                           value="supprimer">

                                    <input type="hidden" name="id"
                                           value="${ind.id}">

                                    <button type="submit"
                                            class="btn btn-sm btn-outline-danger">
                                        Supprimer
                                    </button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>

                    <c:if test="${empty indisponibilites}">
                        <tr>
                            <td colspan="6" class="text-center text-muted py-4">
                                Aucune période d'indisponibilité enregistrée.
                            </td>
                        </tr>
                    </c:if>

                    </tbody>
                </table>
            </div>

        </div>
    </div>

</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
