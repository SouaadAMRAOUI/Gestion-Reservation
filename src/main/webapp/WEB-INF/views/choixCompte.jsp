
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Choix du compte</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container min-vh-100 d-flex justify-content-center align-items-center">

    <div class="card shadow border-0 p-4" style="max-width: 650px; width: 100%;">

        <div class="text-center mb-4">
            <h2 class="fw-bold text-success">ENSA Agadir</h2>
            <h4>Gestion des réservations des salles</h4>
            <p class="text-muted">Veuillez choisir votre type de compte</p>
        </div>

        <div class="row g-3">

            <div class="col-md-6">
                <a href="${pageContext.request.contextPath}/login?type=admin"
                   class="text-decoration-none">

                    <div class="card h-100 text-center p-4 border-success">
                        <div class="fs-1">🛡️</div>
                        <h5 class="text-dark mt-3">Administrateur</h5>
                        <p class="text-muted small">
                            Accéder à l'espace d'administration
                        </p>
                        <span class="btn btn-success">Continuer</span>
                    </div>

                </a>
            </div>

            <div class="col-md-6">
                <a href="${pageContext.request.contextPath}/login?type=utilisateur"
                   class="text-decoration-none">

                    <div class="card h-100 text-center p-4 border-primary">
                        <div class="fs-1">👥</div>
                        <h5 class="text-dark mt-3">Professeur / Étudiant</h5>
                        <p class="text-muted small">
                            Accéder à l'espace utilisateur
                        </p>
                        <span class="btn btn-primary">Continuer</span>
                    </div>

                </a>
            </div>

        </div>

    </div>
</div>

</body>
</html>
