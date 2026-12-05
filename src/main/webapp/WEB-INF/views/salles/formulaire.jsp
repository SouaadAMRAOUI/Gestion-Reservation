
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Salle" %>
<%@ page import="ma.ensa.model.Batiment" %>
<%@ page import="ma.ensa.enums.TypeSalle" %>

<%
    Salle salle = (Salle) request.getAttribute("salle");
    List<Batiment> batiments =
        (List<Batiment>) request.getAttribute("batiments");
    List<TypeSalle> types =
        (List<TypeSalle>) request.getAttribute("typesSalle");

    boolean modification = salle != null;
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier une salle" : "Ajouter une salle" %></title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <div class="mb-4">
        <h2 class="fw-bold">
            <%= modification ? "Modifier une salle" : "Ajouter une salle" %>
        </h2>
        <p class="text-muted">
            Remplissez les informations de la salle.
        </p>
    </div>

    <div class="card border-0 shadow-sm">
        <div class="card-body p-4">

            <% if (request.getAttribute("erreur") != null) { %>
                <div class="alert alert-danger">
                    <%= request.getAttribute("erreur") %>
                </div>
            <% } %>

            <form method="post"
                  action="${pageContext.request.contextPath}/salles">

                <input type="hidden" name="action"
                       value="<%= modification ? "modifier" : "ajouter" %>">

                <% if (modification) { %>
                    <input type="hidden" name="id"
                           value="<%= salle.getId() %>">
                <% } %>

                <div class="mb-3">
                    <label class="form-label">Nom de la salle</label>
                    <input type="text" name="nom"
                           class="form-control"
                           required maxlength="100"
                           value="<%= modification ? salle.getNom() : "" %>"
                           placeholder="Exemple : Salle B12">
                </div>

                <div class="mb-3">
                    <label class="form-label">Capacité</label>
                    <input type="number" name="capacite"
                           class="form-control"
                           required min="1"
                           value="<%= modification ? salle.getCapacite() : "" %>"
                           placeholder="Exemple : 30">
                </div>

                <div class="mb-3">
                    <label class="form-label">Type de salle</label>
                    <select name="type" class="form-select" required>
                        <option value="">-- Choisir un type --</option>

                        <% if (types != null) {
                            for (TypeSalle type : types) {
                                boolean selected = modification &&
                                    salle.getType() == type;
                        %>
                            <option value="<%= type.name() %>"
                                <%= selected ? "selected" : "" %>>
                                <%= type.name() %>
                            </option>
                        <%  }
                           } %>
                    </select>
                </div>

                <div class="mb-4">
                    <label class="form-label">Bâtiment</label>
                    <select name="batimentId" class="form-select" required>
                        <option value="">-- Choisir un bâtiment --</option>

                        <% if (batiments != null) {
                            for (Batiment batiment : batiments) {
                                boolean selected = modification &&
                                    salle.getBatiment().getId().equals(
                                        batiment.getId());
                        %>
                            <option value="<%= batiment.getId() %>"
                                <%= selected ? "selected" : "" %>>
                                <%= batiment.getNom() %>
                            </option>
                        <%  }
                           } %>
                    </select>
                </div>

                <div class="d-flex gap-2">
                    <button type="submit" class="btn btn-success">
                        <%= modification ? "Enregistrer les modifications" : "Ajouter la salle" %>
                    </button>

                    <a href="${pageContext.request.contextPath}/salles"
                       class="btn btn-outline-secondary">
                        Annuler
                    </a>
                </div>

            </form>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
