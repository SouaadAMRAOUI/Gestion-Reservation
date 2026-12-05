
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Batiment" %>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion des bâtiments</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body>

    <!-- Menu administrateur partagé -->
    <jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

    <main class="page-content">

        <!-- En-tête -->
        <div class="page-header">
            <div>
                <h2 class="page-title">Gestion des bâtiments</h2>
                <p class="page-description">
                    Consulter et gérer les bâtiments de l'ENSA Agadir.
                </p>
            </div>

            <a class="btn-ajouter"
               href="${pageContext.request.contextPath}/batiments?action=ajouter">
                + Ajouter un bâtiment
            </a>
        </div>

        <!-- Tableau des bâtiments -->
        <div class="table-container">

            <div class="table-responsive">
                <table class="table table-hover">

                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Nom du bâtiment</th>
                            <th class="text-center">Actions</th>
                        </tr>
                    </thead>

                    <tbody>
                    <%
                        List<Batiment> batiments =
                            (List<Batiment>) request.getAttribute("batiments");

                        if (batiments != null && !batiments.isEmpty()) {
                            for (Batiment b : batiments) {
                    %>

                        <tr>
                            <td><%= b.getId() %></td>

                            <td class="fw-semibold">
                                <%= b.getNom() %>
                            </td>

                            <td class="text-center">
                                <a class="btn-modifier"
                                   href="${pageContext.request.contextPath}/batiments?action=modifier&id=<%= b.getId() %>">
                                    Modifier
                                </a>

                                <a class="btn-supprimer"
                                   href="${pageContext.request.contextPath}/batiments?action=supprimer&id=<%= b.getId() %>"
                                   onclick="return confirm('Voulez-vous vraiment supprimer ce bâtiment ?');">
                                    Supprimer
                                </a>
                            </td>
                        </tr>

                    <%
                            }
                        } else {
                    %>

                        <tr>
                            <td colspan="3" class="empty-message">
                                Aucun bâtiment enregistré pour le moment.
                            </td>
                        </tr>

                    <%
                        }
                    %>
                    </tbody>

                </table>
            </div>

        </div>

    </main>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
