<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Atelier gestion des commandes</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <h1>Tableau de bord des commandes</h1>

    <c:if test="${not empty param.erreur}">
        <p class="erreur">Erreur : <c:out value="${param.erreur}"/></p>
    </c:if>

    <h2>Nouveau client</h2>
    <form method="post" action="${pageContext.request.contextPath}/commandes">
        <input type="hidden" name="action" value="enregistrerClient"/>
        <input type="text" name="nom" placeholder="Nom complet" required/>
        <input type="text" name="telephone" placeholder="Téléphone" required/>
        <button type="submit">Enregistrer</button>
    </form>

    <h2>Liste des commandes</h2>
    <h3>Filtrer par statut</h3>
    <form method="get" action="${pageContext.request.contextPath}/commandes">
        <select name="statut">
            <option value="">-- Tous les statuts --</option>
            <c:forEach var="s" items="${statuts}">
                <option value="${s}" ${param.statut == s.name() ? 'selected' : ''}>${s}</option>
            </c:forEach>
        </select>
        <button type="submit">Filtrer</button>
    </form>

    <table>
        <thead>
            <tr><th>ID</th><th>Client</th><th>Date livraison prévue</th><th>Statut</th><th>Gérer</th></tr>
        </thead>
        <tbody>
            <c:forEach var="e" items="${commandes}">
                <tr>
                    <td>${e.id}</td>
                    <td><c:out value="${e.client.nom}"/></td>
                    <td>${e.dateLivraisonPrevue}</td>
                    <td>${e.statut}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/commandes/detail?id=${e.id}">Détails</a>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <h2>Nouvelle commande</h2>
    <form method="post" action="${pageContext.request.contextPath}/commandes">
        <input type="hidden" name="action" value="creerCommande"/>

        <label>Client :
            <select name="clientId" required>
                <c:forEach var="p" items="${clients}">
                    <option value="${p.id}"><c:out value="${p.nom}"/> (${p.telephone})</option>
                </c:forEach>
            </select>
        </label>
        <label>Date commande :
            <input type="date" name="dateCommande" required/>
        </label>
        <label>Livraison prévue :
            <input type="date" name="dateLivraisonPrevue" required/>
        </label>
        <label>Montant total (Ar) :
            <input type="number" step="0.01" min="0" name="montantTotal" required/>
        </label>
        <label>Acompte versé (Ar) :
            <input type="number" step="0.01" min="0" name="acompteVerse" required/>
        </label>

        <button type="submit">Créer la commande</button>
    </form>
</body>
</html>