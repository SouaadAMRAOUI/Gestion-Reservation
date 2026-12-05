
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ma.ensa.model.Equipement" %>

<%
    Equipement equipement =
        (Equipement) request.getAttribute("equipement");

    boolean modification = equipement != null;
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier" : "Ajouter" %> un équipement</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <h2 class="fw-bold mb-2">
        <%= modification ? "Modifier un équipement" : "Ajouter un équipement" %>
    </h2>

    <p class="text-muted mb-4">
        Renseignez les informations de l'équipement.
    </p>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <% if (request.getAttribute("erreur") != null) { %>
                <div class="alert alert-danger">
                    <%= request.getAttribute("erreur") %>
                </div>
            <% } %>

            <form method="post"
                  action="${pageContext.request.contextPath}/equipements">

                <input type="hidden" name="action"
                       value="<%= modification ? "modifier" : "ajouter" %>">

                <% if (modification) { %>
                    <input type="hidden" name="id"
                           value="<%= equipement.getId() %>">
                <% } %>

                <div class="mb-3">
                    <label class="form-label">Nom de l'équipement</label>
                    <input type="text" name="nom"
                           class="form-control" required maxlength="100"
                           value="<%= modification ? equipement.getNom() : "" %>"
                           placeholder="Exemple : Vidéoprojecteur">
                </div>

                <div class="mb-4">
                    <label class="form-label">Description</label>
                    <textarea name="description" class="form-control"
                              rows="4"
                              placeholder="Description de l'équipement"><%= modification && equipement.getDescription() != null ? equipement.getDescription() : "" %></textarea>
                </div>

                <button type="submit" class="btn btn-success">
                    <%= modification ? "Enregistrer" : "Ajouter" %>
                </button>

                <a href="${pageContext.request.contextPath}/equipements"
                   class="btn btn-outline-secondary">
                    Annuler
                </a>
            </form>

        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
