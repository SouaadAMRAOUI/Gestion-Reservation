
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<nav class="navbar navbar-expand-lg navbar-dark">

    <div class="container-fluid px-4">

        <!-- Logo / Nom -->
        <a class="navbar-brand fw-bold"
           href="${pageContext.request.contextPath}/utilisateurs">
            ENSA Agadir
        </a>

        <!-- Bouton responsive -->
        <button class="navbar-toggler" type="button"
                data-bs-toggle="collapse"
                data-bs-target="#menuAdmin">
            <span class="navbar-toggler-icon"></span>
        </button>

        <!-- Liens du menu -->
        <div class="collapse navbar-collapse" id="menuAdmin">

            <ul class="navbar-nav me-auto">

                <li class="nav-item">
                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/utilisateurs">
                        Utilisateurs
                    </a>
                </li>

                <li class="nav-item">
                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/batiments">
                        Bâtiments
                    </a>
                </li>

                <li class="nav-item">
                   <a class="nav-link" href="${pageContext.request.contextPath}/salles">
                       Gestion des salles
                   </a>
                </li>
                <li class="nav-item">
                    <a class="nav-link"
                       href="${pageContext.request.contextPath}/equipements">
                        Équipements
                    </a>
                </li>
                  <li class="nav-item">
                                    <a class="nav-link"
                                       href="${pageContext.request.contextPath}/admin/indisponibilites">
                                        Indisponibilités des salles
                    </a>
                 </li>

                 <li class="nav-item">
                     <a class="nav-link"
                        href="${pageContext.request.contextPath}/admin/reservations">
                         Gestion des réservations
                     </a>
                 </li>

            </ul>

            <!-- Informations administrateur -->
            <div class="d-flex align-items-center">

                <span class="text-white me-3">
                    Bonjour, ${sessionScope.admin.prenom}
                    ${sessionScope.admin.nom}
                </span>

                <a class="btn btn-light btn-sm"
                   href="${pageContext.request.contextPath}/logout">
                    Déconnexion
                </a>

            </div>

        </div>
    </div>
</nav>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
