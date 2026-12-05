
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Rechercher une salle - ENSA Agadir</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<nav class="navbar navbar-dark bg-success">
    <div class="container">
        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/accueilUtilisateur">
            ENSA Agadir
        </a>

        <a href="${pageContext.request.contextPath}/logout"
           class="btn btn-outline-light">
            Déconnexion
        </a>
    </div>
</nav>

<div class="container py-5">

    <h2 class="text-success mb-4">Rechercher une salle</h2>
    <c:if test="${not empty erreur}">
        <div class="alert alert-danger">
            ${erreur}
        </div>
    </c:if>

    <!-- Formulaire de recherche -->
    <div class="card shadow-sm border-0 mb-4">
        <div class="card-body">

            <form action="${pageContext.request.contextPath}/rechercher-salles"
                  method="get">

                <div class="row g-3">

                    <!-- Filtre par capacité -->
                    <div class="col-md-6">
                        <label class="form-label">Capacité minimale</label>
                        <input type="number"
                               name="capacite"
                               class="form-control"
                               min="1"
                               value="${capacite}"
                               placeholder="Exemple : 30">
                    </div>

                    <!-- Filtre par bâtiment -->
                    <div class="col-md-6">
                        <label class="form-label">Bâtiment</label>
                        <select name="batimentId" class="form-select">
                            <option value="">Tous les bâtiments</option>

                            <c:forEach items="${batiments}" var="batiment">
                                <option value="${batiment.id}"
                                    ${batimentId == batiment.id.toString() ? 'selected' : ''}>
                                    ${batiment.nom}
                                </option>
                            </c:forEach>
                        </select>
                    </div>

                    <!-- Filtre par équipement -->
                    <div class="col-md-6">
                        <label class="form-label">Équipement</label>
                        <select name="equipementId" class="form-select">
                            <option value="">Tous les équipements</option>

                           <c:forEach items="${equipements}" var="equipement">
                               <option value="${equipement.id}"
                                   ${equipementId == equipement.id.toString() ? 'selected' : ''}>
                                   ${equipement.nom}
                               </option>
                           </c:forEach>
                        </select>
                    </div>

                    <!-- Filtre par disponibilité -->
                    <div class="col-md-6">
                        <label class="form-label">Date souhaitée</label>
                       <input type="date"
                              name="date"
                              class="form-control"
                              value="${date}">
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Heure de début</label>
                        <input type="time"
                               name="heureDebut"
                               class="form-control"
                               value="${heureDebut}">
                    </div>

                    <div class="col-md-6">
                        <label class="form-label">Heure de fin</label>
                       <input type="time"
                              name="heureFin"
                              class="form-control"
                              value="${heureFin}">
                    </div>

                </div>

                <div class="mt-4">
                    <button type="submit" class="btn btn-success">
                        Rechercher
                    </button>

                    <a href="${pageContext.request.contextPath}/rechercher-salles"
                       class="btn btn-outline-secondary">
                        Réinitialiser
                    </a>
                </div>

            </form>
        </div>
    </div>

    <!-- Résultats -->
    <h4 class="mb-3">Liste des salles</h4>

    <div class="row g-3">

        <c:choose>
            <c:when test="${empty salles}">
                <div class="col-12">
                    <div class="alert alert-warning">
                        Aucune salle trouvée.
                    </div>
                </div>
            </c:when>

            <c:otherwise>
                <c:forEach items="${salles}" var="salle">
                    <div class="col-md-6 col-lg-4">
                        <div class="card shadow-sm border-0 h-100">
                            <div class="card-body">

                                <h5 class="card-title text-success">
                                    ${salle.nom}
                                </h5>

                                <p class="mb-1">
                                    <strong>Capacité :</strong>
                                    ${salle.capacite} places
                                </p>

                                <p class="mb-1">
                                    <strong>Type :</strong>
                                    ${salle.type}
                                </p>

                                <p class="mb-0">
                                    <strong>Bâtiment :</strong>
                                    ${salle.batiment.nom}
                                </p>

                            </div>
                        </div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>

    </div>

    <div class="mt-4">
        <a href="${pageContext.request.contextPath}/accueilUtilisateur"
           class="btn btn-outline-success">
            Retour à l'accueil
        </a>
    </div>

</div>

</body>
</html>
