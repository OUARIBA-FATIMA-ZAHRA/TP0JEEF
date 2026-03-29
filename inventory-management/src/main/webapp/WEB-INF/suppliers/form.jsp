<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${supplier == null ? 'Ajouter' : 'Modifier'} un fournisseur</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.1.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <jsp:include page="/WEB-INF/fragments/header.jsp" />

    <main class="container mt-4">
        <div class="row justify-content-center">
            <div class="col-md-8">
                <div class="card shadow">
                    <div class="card-header bg-success text-white">
                        <h3 class="mb-0">${supplier == null ? 'Ajouter un fournisseur' : 'Modifier le fournisseur'}</h3>
                    </div>
                    <div class="card-body">
                        <c:if test="${not empty error}">
                            <div class="alert alert-danger alert-dismissible fade show" role="alert">
                                ${error}
                                <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
                            </div>
                        </c:if>

                        <form action="${pageContext.request.contextPath}/suppliers/${supplier == null ? 'create' : 'update'}" method="post">
                            <c:if test="${supplier != null}">
                                <input type="hidden" name="id" value="${supplier.id}">
                            </c:if>

                            <div class="mb-3">
                                <label for="companyName" class="form-label">Nom de la société *</label>
                                <input type="text" class="form-control" id="companyName" name="companyName"
                                       value="${supplier.companyName}" required>
                            </div>

                            <div class="mb-3">
                                <label for="taxId" class="form-label">Numéro TVA</label>
                                <input type="text" class="form-control" id="taxId" name="taxId"
                                       value="${supplier.taxId}" placeholder="Laisser vide si non disponible">
                                <div class="form-text">Laissez vide si vous n'avez pas de numéro TVA.</div>
                            </div>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label for="email" class="form-label">Email</label>
                                    <input type="email" class="form-control" id="email" name="email"
                                           value="${supplier.email}">
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label for="phone" class="form-label">Téléphone</label>
                                    <input type="tel" class="form-control" id="phone" name="phone"
                                           value="${supplier.phone}">
                                </div>
                            </div>

                            <div class="mb-3">
                                <label for="address" class="form-label">Adresse</label>
                                <textarea class="form-control" id="address" name="address" rows="2">${supplier.address}</textarea>
                            </div>

                            <div class="row">
                                <div class="col-md-4 mb-3">
                                    <label for="city" class="form-label">Ville</label>
                                    <input type="text" class="form-control" id="city" name="city"
                                           value="${supplier.city}">
                                </div>
                                <div class="col-md-4 mb-3">
                                    <label for="postalCode" class="form-label">Code postal</label>
                                    <input type="text" class="form-control" id="postalCode" name="postalCode"
                                           value="${supplier.postalCode}">
                                </div>
                                <div class="col-md-4 mb-3">
                                    <label for="country" class="form-label">Pays</label>
                                    <input type="text" class="form-control" id="country" name="country"
                                           value="${supplier.country}">
                                </div>
                            </div>

                            <div class="row">
                                <div class="col-md-6 mb-3">
                                    <label for="paymentTerms" class="form-label">Conditions de paiement</label>
                                    <input type="text" class="form-control" id="paymentTerms" name="paymentTerms"
                                           value="${supplier.paymentTerms}" placeholder="Ex: 30 jours">
                                </div>
                                <div class="col-md-6 mb-3">
                                    <label for="creditLimit" class="form-label">Limite de crédit</label>
                                    <input type="number" step="0.01" class="form-control" id="creditLimit" name="creditLimit"
                                           value="${supplier.creditLimit}">
                                </div>
                            </div>

                            <div class="mb-3 form-check">
                                <input type="checkbox" class="form-check-input" id="active" name="active"
                                       <c:if test="${supplier.active}">checked</c:if>>
                                <label class="form-check-label" for="active">Fournisseur actif</label>
                            </div>

                            <div class="d-flex justify-content-between">
                                <a href="${pageContext.request.contextPath}/suppliers" class="btn btn-secondary">Annuler</a>
                                <button type="submit" class="btn btn-success">Enregistrer</button>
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