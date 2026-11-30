
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Utilisateur" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%
    List<Utilisateur> utilisateurs =
            (List<Utilisateur>) request.getAttribute("utilisateurs");

    Utilisateur admin =
            (Utilisateur) session.getAttribute("admin");

    if (admin == null) {
        response.sendRedirect(request.getContextPath() + "/login");
        return;
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des utilisateurs</title>
   <link rel="stylesheet"
             href="${pageContext.request.contextPath}/assets/css/style.css">
                <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
                       rel="stylesheet">

   <style>
        body {
            background: #f5f6fa;
             margin: 0;
                padding: 0;
        }

        .navbar {
            background: #198754;
                margin-top: 0;

        }

        .container {
            margin-top: 35px;
        }

        .card {
            border: none;
            box-shadow: 0 2px 10px rgba(0,0,0,0.08);
        }
    </style>
</head>

<body>


 <jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />


<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

<div class="container">

    <div class="d-flex justify-content-between align-items-center mb-4">

        <div>
            <h3>Gestion des utilisateurs</h3>
            <p class="text-muted">
                Consulter et gérer les comptes utilisateurs.
            </p>
        </div>

        <a href="<%= request.getContextPath() %>/utilisateurs?action=nouveau"
           class="btn btn-success">
            + Ajouter un utilisateur
        </a>

    </div>

    <div class="card">

        <div class="card-header bg-white py-3">
            <h5 class="mb-0">Liste des utilisateurs</h5>
        </div>

        <div class="card-body">

            <div class="table-responsive">

                <table class="table table-hover table-bordered align-middle">

                    <thead class="table-success">
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Prénom</th>
                        <th>Email</th>
                        <th>Rôle</th>
                    </tr>
                    </thead>

                    <tbody>

                    <%
                        if (utilisateurs != null && !utilisateurs.isEmpty()) {

                            for (Utilisateur u : utilisateurs) {
                    %>

                    <tr>
                        <td><%= u.getId() %></td>
                        <td><%= u.getNom() %></td>
                        <td><%= u.getPrenom() %></td>
                        <td><%= u.getEmail() %></td>

                        <td>
                            <span class="badge bg-secondary">
                                <%= u.getRole() %>
                            </span>
                        </td>
                    </tr>

                    <%
                            }

                        } else {
                    %>

                    <tr>
                        <td colspan="5" class="text-center text-muted">
                            Aucun utilisateur trouvé.
                        </td>
                    </tr>

                    <%
                        }
                    %>

                    </tbody>

                </table>

            </div>

        </div>
    </div>

</div>

</body>
</html>
