
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Equipement" %>

<%
    List<Equipement> equipements =
        (List<Equipement>) request.getAttribute("equipements");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des équipements</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h2 class="fw-bold">Gestion des équipements</h2>
            <p class="text-muted mb-0">
                Gérer les équipements disponibles dans les salles.
            </p>
        </div>

        <a href="${pageContext.request.contextPath}/equipements?action=ajouter"
           class="btn btn-success">
            + Ajouter un équipement
        </a>
    </div>

    <% if (request.getAttribute("erreur") != null) { %>
        <div class="alert alert-danger">
            <%= request.getAttribute("erreur") %>
        </div>
    <% } %>

    <div class="card border-0 shadow-sm">
        <div class="card-body">
            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead class="table-light">
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Description</th>
                        <th class="text-center">Actions</th>
                    </tr>
                    </thead>

                    <tbody>
                    <% if (equipements != null && !equipements.isEmpty()) {
                        for (Equipement e : equipements) { %>

                        <tr>
                            <td><%= e.getId() %></td>
                            <td class="fw-semibold"><%= e.getNom() %></td>
                            <td><%= e.getDescription() == null ? "" : e.getDescription() %></td>
                            <td class="text-center">
                                <a class="btn btn-sm btn-outline-primary"
                                   href="${pageContext.request.contextPath}/equipements?action=modifier&id=<%= e.getId() %>">
                                    Modifier
                                </a>

                                <a class="btn btn-sm btn-outline-danger"
                                   href="${pageContext.request.contextPath}/equipements?action=supprimer&id=<%= e.getId() %>"
                                   onclick="return confirm('Supprimer cet équipement ?');">
                                    Supprimer
                                </a>
                            </td>
                        </tr>

                    <%  }
                       } else { %>

                        <tr>
                            <td colspan="4" class="text-center text-muted py-4">
                                Aucun équipement enregistré.
                            </td>
                        </tr>

                    <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
