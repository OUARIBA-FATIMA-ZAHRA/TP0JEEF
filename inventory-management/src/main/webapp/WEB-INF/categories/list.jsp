<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Liste des Catégories</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/WEB-INF/fragments/header.jsp" />

    <main class="container mt-4">
        <div class="d-flex justify-content-between align-items-center mb-4">
            <h2>Liste des catégories</h2>
            <div>
                <a href="${pageContext.request.contextPath}/categories/new" class="btn btn-primary">
                    Nouvelle catégorie
                </a>
            </div>
        </div>

        <div class="row mb-3">
            <div class="col-md-6">
                <form action="${pageContext.request.contextPath}/categories/search" method="get" class="d-flex">
                    <input type="text" class="form-control me-2" name="keyword" placeholder="Rechercher une catégorie..." value="${searchKeyword}">
                    <button type="submit" class="btn btn-outline-primary">Rechercher</button>
                </form>
            </div>
        </div>

        <c:if test="${not empty error}">
            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                ${error}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <c:if test="${not empty success}">
            <div class="alert alert-success alert-dismissible fade show" role="alert">
                ${success}
                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
            </div>
        </c:if>

        <div class="table-responsive">
            <table class="table table-striped table-hover">
                <thead class="table-dark">
                    <tr>
                        <th>ID</th>
                        <th>Code</th>
                        <th>Nom</th>
                        <th>Description</th>
                        <th>Statut</th>
                        <th>Ordre</th>
                        <th>Date création</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="category" items="${categories}">
                        <tr>
                            <td>${category.id}</td>
                            <td><strong>${category.categoryCode}</strong></td>
                            <td>${category.categoryName}</td>
                            <td>${category.description}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${category.active}">
                                        <span class="badge bg-success">Actif</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge bg-secondary">Inactif</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <td>${category.displayOrder}</td>
                            <td>${category.formattedCreatedAt}</td>
                            <td>
                                <a href="${pageContext.request.contextPath}/categories/edit?id=${category.id}" class="btn btn-sm btn-warning">Modifier</a>
                                <a href="${pageContext.request.contextPath}/categories/delete?id=${category.id}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Êtes-vous sûr de vouloir supprimer cette catégorie ?')">
                                    Supprimer
                                </a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </div>

        <c:if test="${empty categories}">
            <div class="alert alert-info text-center">
                Aucune catégorie trouvée.
            </div>
        </c:if>
    </main>

    <jsp:include page="/WEB-INF/fragments/footer.jsp" />
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>