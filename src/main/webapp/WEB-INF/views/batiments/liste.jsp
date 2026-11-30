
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

    <style>
        body {
            background-color: #f5f7fa;
            margin: 0;
            padding: 0;
            font-family: Arial, sans-serif;
        }

        .page-content {
            padding: 30px 40px;
        }

        .page-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 25px;
            flex-wrap: wrap;
            gap: 15px;
        }

        .page-title {
            color: #198754;
            font-weight: 700;
            margin-bottom: 5px;
        }

        .page-description {
            color: #6c757d;
            margin: 0;
        }

        .btn-ajouter {
            background-color: #198754;
            color: white;
            padding: 10px 18px;
            border-radius: 7px;
            text-decoration: none;
            font-weight: 600;
            transition: 0.2s;
        }

        .btn-ajouter:hover {
            background-color: #146c43;
            color: white;
        }

        .table-container {
            background: white;
            border-radius: 12px;
            padding: 20px;
            box-shadow: 0 3px 12px rgba(0,0,0,0.06);
        }

        .table {
            margin-bottom: 0;
            vertical-align: middle;
        }

        .table thead th {
            background-color: #198754;
            color: white;
            padding: 14px;
            font-weight: 600;
        }

        .table tbody td {
            padding: 13px;
        }

        .table tbody tr:hover {
            background-color: #f1f8f4;
        }

        .btn-modifier {
            background-color: #ffc107;
            color: #212529;
            padding: 6px 12px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 13px;
            font-weight: 600;
        }

        .btn-modifier:hover {
            background-color: #e0a800;
            color: #212529;
        }

        .btn-supprimer {
            background-color: #dc3545;
            color: white;
            padding: 6px 12px;
            border-radius: 5px;
            text-decoration: none;
            font-size: 13px;
            font-weight: 600;
        }

        .btn-supprimer:hover {
            background-color: #bb2d3b;
            color: white;
        }

        .empty-message {
            text-align: center;
            color: #6c757d;
            padding: 25px;
        }

        @media (max-width: 768px) {
            .page-content {
                padding: 20px 15px;
            }

            .page-header {
                align-items: flex-start;
                flex-direction: column;
            }
        }
    </style>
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
