<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des Fournisseurs</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/WEB-INF/fragments/header.jsp" />

    <main class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Liste des fournisseurs</h2>
            <div>
                <a href="${pageContext.request.contextPath}/suppliers/new" class="btn btn-success">
                    Nouveau fournisseur
                </a>
            </div>
        </div>

        <div class="row mb-3">
            <div class="col-md-6">
                <form action="${pageContext.request.contextPath}/suppliers/search" method="get" class="d-flex">
                    <input type="text" class="form-control me-2" name="keyword" placeholder="Rechercher un fournisseur..." value="${searchKeyword}">
                    <button type="submit" class="btn btn-outline-success">Rechercher</button>
                </form>
            </div>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <div class="table-responsive">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Société</th>
                        <th>Email</th>
                        <th>Téléphone</th>
                        <th>Ville</th>
                        <th>Statut</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="supplier" items="${suppliers}">
                        <tr>
                            <td>${supplier.id}</td>
                            <td><strong>${supplier.companyName}</strong></td>
                            <td>${supplier.email}</td>
                            <td>${supplier.phone}</td>
                            <td>${supplier.city}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${supplier.active}">
                                        <span class="badge bg-success">Actif</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Inactif</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>
                                <a href="${pageContext.request.contextPath}/suppliers/edit?id=${supplier.id}" class="btn btn-sm btn-warning">Modifier</a>
                                <a href="${pageContext.request.contextPath}/suppliers/delete?id=${supplier.id}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Êtes-vous sûr de vouloir supprimer ce fournisseur ?')">
                                    Supprimer
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <c:if test="${empty suppliers}">
            <div class="alert alert-info text-center">
                Aucun fournisseur trouvé.
            </div>
        </c:if>
    </main>

    <jsp:include page="/WEB-INF/fragments/footer.jsp" />
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>