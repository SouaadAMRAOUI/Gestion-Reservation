
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Connexion utilisateur</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container min-vh-100 d-flex justify-content-center align-items-center">

    <div class="card shadow border-0 p-4" style="max-width: 450px; width: 100%;">

        <div class="text-center mb-4">
            <h2 class="text-success fw-bold">ENSA Agadir</h2>
            <h4>Connexion</h4>
            <p class="text-muted">Professeur / Étudiant</p>
        </div>

        <% if (request.getAttribute("erreur") != null) { %>
            <div class="alert alert-danger">
                ${erreur}
            </div>
                <% } %>
        <% if (request.getAttribute("messageSucces") != null) { %>
            <div class="alert alert-success">
                ${messageSucces}
            </div>
        <% } %>
        <form action="${pageContext.request.contextPath}/login" method="post">

            <input type="hidden" name="typeCompte" value="utilisateur">

            <div class="mb-3">
                <label class="form-label">Adresse email</label>
                <input type="email" name="email" class="form-control"
                       required>
            </div>

            <div class="mb-3">
                <label class="form-label">Mot de passe</label>
                <input type="password" name="motDePasse"
                       class="form-control" required>
            </div>

            <button type="submit" class="btn btn-primary w-100">
                Se connecter
            </button>

        </form>

        <div class="text-center mt-3">
            <a href="${pageContext.request.contextPath}/inscription"
               class="text-decoration-none">
                Vous n'avez pas de compte ? Créer un compte
            </a>
        </div>

        <div class="text-center mt-2">
            <a href="${pageContext.request.contextPath}/login?type=utilisateur"
               class="text-decoration-none">
                Retour
            </a>
        </div>

    </div>
</div>

</body>
</html>
