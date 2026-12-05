
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Salle" %>

<%
    List<Salle> salles =
        (List<Salle>) request.getAttribute("salles");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des salles</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <div class="d-flex justify-content-between align-items-center mb-4">
        <div>
            <h2 class="fw-bold">Gestion des salles</h2>
            <p class="text-muted mb-0">
                Consulter et gérer les salles de l'ENSA Agadir.
            </p>
        </div>

        <a href="${pageContext.request.contextPath}/salles?action=ajouter"
           class="btn btn-success">
            + Ajouter une salle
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
                        <th>Type</th>
                        <th>Capacité</th>
                        <th>Bâtiment</th>
                        <th class="text-center">Actions</th>
                    </tr>
                    </thead>

                    <tbody>
                    <% if (salles != null && !salles.isEmpty()) {
                        for (Salle salle : salles) { %>

                        <tr>
                            <td><%= salle.getId() %></td>
                            <td class="fw-semibold">
                                <%= salle.getNom() %>
                            </td>
                            <td>
                                <span class="badge bg-success-subtle text-success">
                                    <%= salle.getType() %>
                                </span>
                            </td>
                            <td><%= salle.getCapacite() %> places</td>
                            <td><%= salle.getBatiment().getNom() %></td>

                            <td class="text-center">
                                <a class="btn btn-sm btn-outline-primary"
                                   href="${pageContext.request.contextPath}/salles?action=modifier&id=<%= salle.getId() %>">
                                    Modifier
                                </a>

                                <a class="btn btn-sm btn-outline-danger"
                                   href="${pageContext.request.contextPath}/salles?action=supprimer&id=<%= salle.getId() %>"
                                   onclick="return confirm('Voulez-vous vraiment supprimer cette salle ?');">
                                    Supprimer
                                </a>
                                <a class="btn btn-sm btn-outline-success"
                                   href="${pageContext.request.contextPath}/salle-equipements?salleId=<%= salle.getId() %>">
                                    Équipements
                                </a>
                            </td>
                        </tr>

                    <%  }
                       } else { %>

                        <tr>
                            <td colspan="6" class="text-center text-muted py-4">
                                Aucune salle enregistrée.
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
