
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Connexion Administrateur</title>

    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f2f4f7;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }

        .login-container {
            background: white;
            width: 350px;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 3px 12px #ccc;
        }

        h2 {
            text-align: center;
            color: #198754;
        }

        input {
            width: 100%;
            padding: 11px;
            margin: 10px 0;
            box-sizing: border-box;
        }

        button {
            width: 100%;
            padding: 12px;
            background: #198754;
            color: white;
            border: none;
            cursor: pointer;
            margin-top: 10px;
        }

        .erreur {
            color: red;
            text-align: center;
        }
    </style>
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
