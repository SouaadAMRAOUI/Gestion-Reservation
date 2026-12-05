
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.ensa.model.Salle" %>
<%@ page import="ma.ensa.model.Equipement" %>
<%@ page import="ma.ensa.model.SalleEquipement" %>

<%
    Salle salle = (Salle) request.getAttribute("salle");

    List<Equipement> equipements =
        (List<Equipement>) request.getAttribute("equipements");

    List<SalleEquipement> associations =
        (List<SalleEquipement>) request.getAttribute("associations");
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Équipements de la salle</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css?v=violet2">
</head>

<body class="bg-light">

<jsp:include page="/WEB-INF/views/partager/menuAdmin.jsp" />

<div class="container py-4">

    <% if (salle != null) { %>

        <h2 class="fw-bold">Équipements de <%= salle.getNom() %></h2>
        <p class="text-muted">
            Bâtiment : <%= salle.getBatiment().getNom() %>
        </p>

        <div class="card border-0 shadow-sm mb-4">
            <div class="card-body">
                <h5 class="mb-3">Ajouter un équipement à cette salle</h5>

                <form method="post"
                      action="${pageContext.request.contextPath}/salle-equipements">

                    <input type="hidden" name="action" value="ajouter">
                    <input type="hidden" name="salleId"
                           value="<%= salle.getId() %>">

                    <div class="row g-3 align-items-end">

                        <div class="col-md-6">
                            <label class="form-label">Équipement</label>

                            <select name="equipementId"
                                    class="form-select" required>

                                <option value="">Choisir un équipement</option>

                                <% if (equipements != null) {
                                    for (Equipement e : equipements) { %>

                                    <option value="<%= e.getId() %>">
                                        <%= e.getNom() %>
                                    </option>

                                <%  }
                                   } %>

                            </select>
                        </div>

                        <div class="col-md-3">
                            <label class="form-label">Quantité</label>
                            <input type="number" name="quantite"
                                   class="form-control"
                                   min="1" value="1" required>
                        </div>

                        <div class="col-md-3">
                            <button type="submit"
                                    class="btn btn-success w-100">
                                Ajouter
                            </button>
                        </div>

                    </div>
                </form>
            </div>
        </div>

        <div class="card border-0 shadow-sm">
            <div class="card-body">

                <h5 class="mb-3">Liste des équipements associés</h5>

                <div class="table-responsive">
                    <table class="table table-hover align-middle">

                        <thead class="table-light">
                        <tr>
                            <th>Équipement</th>
                            <th>Quantité</th>
                            <th>Action</th>
                        </tr>
                        </thead>

                        <tbody>

                        <% if (associations != null && !associations.isEmpty()) {
                            for (SalleEquipement se : associations) { %>

                            <tr>
                                <td><%= se.getEquipement().getNom() %></td>
                                <td><%= se.getQuantite() %></td>

                                <td>
                                    <form method="post"
                                          action="${pageContext.request.contextPath}/salle-equipements"
                                          onsubmit="return confirm('Retirer cet équipement de la salle ?');">

                                        <input type="hidden" name="action"
                                               value="supprimer">

                                        <input type="hidden" name="salleId"
                                               value="<%= salle.getId() %>">

                                        <input type="hidden" name="id"
                                               value="<%= se.getId() %>">

                                        <button type="submit"
                                                class="btn btn-sm btn-outline-danger">
                                            Retirer
                                        </button>
                                    </form>
                                </td>
                            </tr>

                        <%  }
                           } else { %>

                            <tr>
                                <td colspan="3"
                                    class="text-center text-muted py-4">
                                    Aucun équipement associé à cette salle.
                                </td>
                            </tr>

                        <% } %>

                        </tbody>
                    </table>
                </div>

            </div>
        </div>

    <% } else { %>

        <div class="alert alert-danger">Salle introuvable.</div>

    <% } %>

    <a href="${pageContext.request.contextPath}/salles"
       class="btn btn-outline-secondary mt-3">
        Retour aux salles
    </a>

</div>

</body>
</html>
