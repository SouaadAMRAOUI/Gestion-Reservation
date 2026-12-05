
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Espace utilisateur</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container min-vh-100 d-flex justify-content-center align-items-center">

    <div class="card shadow border-0 p-4" style="max-width: 600px; width: 100%;">

        <div class="text-center mb-4">
            <h2 class="text-success fw-bold">ENSA Agadir</h2>
            <h4>Espace professeur / étudiant</h4>
            <p class="text-muted">Que souhaitez-vous faire ?</p>
        </div>

        <div class="d-grid gap-3">

            <a href="${pageContext.request.contextPath}/login?type=connexion"
               class="btn btn-primary btn-lg">
                Se connecter
            </a>

            <a href="${pageContext.request.contextPath}/inscription"
               class="btn btn-success btn-lg">
                Créer un compte
            </a>

            <a href="${pageContext.request.contextPath}/login"
               class="btn btn-outline-secondary">
                Retour
            </a>

        </div>

    </div>
</div>

</body>
</html>
