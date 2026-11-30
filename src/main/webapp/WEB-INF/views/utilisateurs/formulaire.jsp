
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ma.ensa.model.Utilisateur" %>

<%
    Utilisateur admin =
            (Utilisateur) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }

    String motDePasse = (String) request.getAttribute("motDePasseGenere");
    String erreur = (String) request.getAttribute("erreur");
%>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>Créer un utilisateur</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <style>
        body {
            background: #f5f6fa;
        }

        .navbar {
            background: #198754;
        }

        .container {
            margin-top: 40px;
            max-width: 750px;
        }

        .card {
            border: none;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }
    </style>
</head>

<body>

 <jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container">

    <div class="mb-4">
        <h3>Créer un utilisateur</h3>
        <p class="text-muted">
            Remplissez les informations du nouvel utilisateur.
        </p>
    </div>

    <% if (erreur != null) { %>

        <div class="alert alert-danger">
            <%= erreur %>
        </div>

    <% } %>

    <% if (motDePasse != null) { %>

        <div class="alert alert-success">

            <h5>Utilisateur créé avec succès !</h5>

            <p class="mb-2">
                Voici le mot de passe généré automatiquement :
            </p>

            <div class="input-group">
                <input type="text"
                       class="form-control fw-bold"
                       id="motDePasse"
                       value="<%= motDePasse %>"
                       readonly>

                <button class="btn btn-success"
                        type="button"
                        onclick="copierMotDePasse()">
                    Copier
                </button>
            </div>

            <small class="text-danger d-block mt-2">
                Attention : communiquez ce mot de passe à l'utilisateur
                et conservez-le avant de quitter cette page.
            </small>

        </div>

    <% } %>

    <div class="card">

        <div class="card-body p-4">

            <form action="<%= request.getContextPath() %>/utilisateurs"
                  method="post">

                <div class="mb-3">
                    <label class="form-label">Nom</label>

                    <input type="text"
                           name="nom"
                           class="form-control"
                           placeholder="Saisir le nom"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Prénom</label>

                    <input type="text"
                           name="prenom"
                           class="form-control"
                           placeholder="Saisir le prénom"
                           required>
                </div>

                <div class="mb-3">
                    <label class="form-label">Adresse email</label>

                    <input type="email"
                           name="email"
                           class="form-control"
                           placeholder="exemple@ensa.ma"
                           required>
                </div>

                <div class="mb-4">
                    <label class="form-label">Rôle</label>

                    <select name="role" class="form-select" required>

                        <option value="">Choisir un rôle</option>

                        <option value="ADMIN">Administrateur</option>
                        <option value="PROF">Professeur</option>
                        <option value="ETUDIANT">Étudiant</option>

                    </select>
                </div>

                <div class="d-flex justify-content-between">

                    <a href="<%= request.getContextPath() %>/utilisateurs"
                       class="btn btn-secondary">
                        Retour
                    </a>

                    <button type="submit" class="btn btn-success">
                        Créer le compte
                    </button>

                </div>

            </form>

        </div>
    </div>

</div>

<script>
    function copierMotDePasse() {
        const champ = document.getElementById("motDePasse");

        navigator.clipboard.writeText(champ.value)
            .then(() => alert("Mot de passe copié !"))
            .catch(() => {
                champ.select();
                document.execCommand("copy");
                alert("Mot de passe copié !");
            });
    }
</script>

</body>
</html>
