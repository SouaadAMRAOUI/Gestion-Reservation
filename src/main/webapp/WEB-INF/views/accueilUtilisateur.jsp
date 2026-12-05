
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ma.ensa.model.Utilisateur" %>

<%
    Utilisateur utilisateur =
            (Utilisateur) request.getAttribute("utilisateur");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Espace utilisateur - ENSA Agadir</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<nav class="navbar navbar-expand-lg navbar-dark bg-success">
    <div class="container">
        <a class="navbar-brand fw-bold" href="#">
            ENSA Agadir
        </a>

        <a href="${pageContext.request.contextPath}/logout"
           class="btn btn-outline-light">
            Déconnexion
        </a>
    </div>
</nav>

<div class="container py-5">

    <div class="card shadow-sm border-0 p-4 mb-4">

        <h3 class="text-success">
            Bienvenue <%= utilisateur.getPrenom() %> !
        </h3>

        <p class="text-muted mb-1">
            Vous êtes connecté à votre espace personnel.
        </p>

        <p>
            <strong>Nom :</strong>
            <%= utilisateur.getNom() %>
        </p>

        <p>
            <strong>Email :</strong>
            <%= utilisateur.getEmail() %>
        </p>

        <p>
            <strong>Type de compte :</strong>
            <%= utilisateur.getRole() %>
        </p>

    </div>


    <h4 class="mb-3">Mes fonctionnalités</h4>
     <!-- Nouvelle réservation -->
        <div class="col-md-6">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Réserver une salle</h5>
                    <p class="card-text text-muted">
                        Effectuer une nouvelle demande de réservation.
                    </p>
                    <a href="${pageContext.request.contextPath}/reservations"
                       class="btn btn-success">
                        Nouvelle réservation
                    </a>
                </div>
            </div>
        </div>

        <!-- Mes réservations -->
        <div class="col-md-6">
            <div class="card shadow-sm h-100">
                <div class="card-body">
                    <h5 class="card-title">Mes réservations</h5>
                    <p class="card-text text-muted">
                        Consulter l'état de mes demandes.
                    </p>
                    <a href="${pageContext.request.contextPath}/mes-reservations"
                       class="btn btn-outline-success">
                        Voir mes réservations
                    </a>
                </div>
            </div>
        </div>


      <div class="col-md-6">
          <div class="card border-0 shadow-sm h-100 p-3">
              <h5>Consulter les salles</h5>

              <p class="text-muted">
                  Consulter et rechercher les salles selon la capacité,
                  le bâtiment, les équipements et la disponibilité.
              </p>

              <a href="${pageContext.request.contextPath}/rechercher-salles"
                 class="btn btn-success">
                  Rechercher une salle
              </a>
          </div>
      </div>


</div>

</body>
</html>
