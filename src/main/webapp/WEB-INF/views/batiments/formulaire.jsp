<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="ma.ensa.model.Batiment" %>

<%
    Batiment batiment = (Batiment) request.getAttribute("batiment");
    boolean modification = batiment != null;
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title><%= modification ? "Modifier" : "Ajouter" %> un bâtiment</title>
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
    <h1><%= modification ? "Modifier" : "Ajouter" %> un bâtiment</h1>

    <form action="${pageContext.request.contextPath}/batiments" method="post">

        <input type="hidden" name="action"
               value="<%= modification ? "modifier" : "ajouter" %>">

        <% if (modification) { %>
            <input type="hidden" name="id" value="<%= batiment.getId() %>">
        <% } %>

        <label>Nom du bâtiment :</label>

        <input
            type="text"
            name="nom"
            value="<%= modification ? batiment.getNom() : "" %>"
            required
        >

        <br><br>

        <button type="submit">
            <%= modification ? "Enregistrer les modifications" : "Ajouter" %>
        </button>

    </form>

    <br>

    <a href="${pageContext.request.contextPath}/batiments">
        Retour à la liste
    </a>

</body>
</html>