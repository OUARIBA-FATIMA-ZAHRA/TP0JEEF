<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${category == null ? 'Ajouter' : 'Modifier'} une catégorie - Gestion d'Inventaire</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/WEB-INF/fragments/header.jsp" />

    <main class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow">
                    <div class="card-header bg-primary text-white">
                        <h3 class="mb-0">${category == null ? 'Ajouter une catégorie' : 'Modifier la catégorie'}</h3>
                    </div>
                    <div class="card-body">
                        <form action="${pageContext.request.contextPath}/categories/${category == null ? 'create' : 'update'}"
                              method="post">
                            <c:if test="${category != null}">
                                <input type="hidden" name="id" value="${category.id}">
                            </c:if>

                            <div class="mb-3">
                                <label for="categoryCode" class="form-label">Code catégorie *</label>
                                <input type="text" class="form-control" id="categoryCode" name="categoryCode"
                                       value="${category.categoryCode}" required
                                       pattern="[A-Z0-9]{2,20}"
                                       title="Code doit contenir 2 à 20 caractères alphanumériques majuscules">
                                <div class="form-text">Code unique, lettres majuscules et chiffres uniquement.</div>
                            </div>

                            <div class="mb-3">
                                <label for="categoryName" class="form-label">Nom catégorie *</label>
                                <input type="text" class="form-control" id="categoryName" name="categoryName"
                                       value="${category.categoryName}" required>
                            </div>

                            <div class="mb-3">
                                <label for="description" class="form-label">Description</label>
                                <textarea class="form-control" id="description" name="description" rows="3">${category.description}</textarea>
                            </div>

                            <div class="mb-3 form-check">
                                <input type="checkbox" class="form-check-input" id="active" name="active"
                                       <c:if test="${category.active}">checked</c:if>>
                                <label class="form-check-label" for="active">Catégorie active</label>
                            </div>

                            <div class="mb-3">
                                <label for="displayOrder" class="form-label">Ordre d'affichage</label>
                                <input type="number" class="form-control" id="displayOrder" name="displayOrder"
                                       value="${category.displayOrder}">
                            </div>

                            <div class="d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary">Annuler</a>
                                <button type="submit" class="btn btn-primary">Enregistrer</button>
                            </div>
                        </form>
                    </div>
                </div>
            </div>
        </div>
    </main>

    <jsp:include page="/WEB-INF/fragments/footer.jsp" />

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>