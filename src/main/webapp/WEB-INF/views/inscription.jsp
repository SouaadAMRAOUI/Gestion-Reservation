
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Créer un compte - ENSA Agadir</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<div class="container min-vh-100 d-flex justify-content-center align-items-center py-4">

    <div class="card shadow border-0 p-4"
         style="max-width: 550px; width: 100%;">

        <div class="text-center mb-4">
            <h2 class="text-success fw-bold">ENSA Agadir</h2>
            <h4>Créer un compte</h4>
            <p class="text-muted">Professeur / Étudiant</p>
        </div>

        <% if (request.getAttribute("erreur") != null) { %>
            <div class="alert alert-danger">
                ${erreur}
            </div>
        <% } %>

        <form action="${pageContext.request.contextPath}/inscription"
              method="post">

            <div class="mb-3">
                <label class="form-label">Nom</label>
                <input type="text" name="nom"
                       class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Prénom</label>
                <input type="text" name="prenom"
                       class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Adresse email</label>
                <input type="email" name="email"
                       class="form-control" required>
            </div>

            <div class="mb-3">
                <label class="form-label">Type de compte</label>
                <select name="role" class="form-select" required>
                    <option value="">Choisir votre rôle</option>
                    <option value="PROF">Professeur</option>
                    <option value="ETUDIANT">Étudiant</option>
                </select>
            </div>

            <div class="mb-3">
                <label class="form-label">Mot de passe</label>
                <input type="password" name="motDePasse"
                       class="form-control" minlength="8" required>
                <small class="text-muted">
                    Minimum 8 caractères.
                </small>
            </div>

            <div class="mb-3">
                <label class="form-label">Confirmer le mot de passe</label>
                <input type="password" name="confirmation"
                       class="form-control" minlength="8" required>
            </div>

            <button type="submit" class="btn btn-success w-100">
                Créer mon compte
            </button>

        </form>

        <div class="text-center mt-3">
            <a href="${pageContext.request.contextPath}/login?type=connexion"
               class="text-decoration-none">
                Déjà un compte ? Se connecter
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
