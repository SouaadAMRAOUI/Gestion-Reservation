
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion Administrateur</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body>

<div class="login-container">

    <h2>Connexion Admin</h2>

    <% if (request.getAttribute("erreur") != null) { %>
        <p class="erreur">
            <%= request.getAttribute("erreur") %>
        </p>
    <% } %>

    <form action="${pageContext.request.contextPath}/login"
          method="post">

        <label>Email :</label>
        <input type="email" name="email"
               placeholder="Votre email" required>

        <label>Mot de passe :</label>
        <input type="password" name="motDePasse"
               placeholder="Votre mot de passe" required>

        <button type="submit">Se connecter</button>

    </form>

</div>

</body>
</html>
