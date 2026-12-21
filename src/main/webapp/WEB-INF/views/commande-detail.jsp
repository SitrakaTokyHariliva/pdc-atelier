<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Commande #${commande.id}</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/style.css">
</head>
<body>
    <p><a href="${pageContext.request.contextPath}/commandes">Retour au tableau de bord</a></p>

    <h1>Commande #${commande.id} - Client : <c:out value="${commande.client.nom}"/></h1>

    <c:if test="${not empty param.erreur}">
        <p class="erreur">Action refusée : <c:out value="${param.erreur}"/></p>
    </c:if>

    <ul>
        <li>Statut actuel : ${commande.statut}</li>
        <li>Montant total : ${commande.montantTotal} Ar</li>
        <li>Déjà versé : ${commande.acompteVerse} Ar</li>
        <li>Reste à payer : ${commande.calculerResteAPayer()} Ar</li>
        <li>Livraison prévue : ${commande.dateLivraisonPrevue}</li>
        <c:if test="${not empty commande.dateLivraisonDefinitive}">
            <li>Livré le : ${commande.dateLivraisonDefinitive}</li>
        </c:if>
    </ul>

    <h2>Actions sur le cycle de vie</h2>

    <c:if test="${commande.statut.name() == 'ENREGISTREMENT'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="mettreEnReleveMesure"/>
            <button type="submit">Passer en prise de mesures</button>
        </form>
    </c:if>

    <c:if test="${commande.statut.name() == 'RELEVE_MESURE'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="mettreEnAttente"/>
            <button type="submit">Mettre en attente</button>
        </form>
    </c:if>

    <c:if test="${commande.statut.name() == 'EN_ATTENTE'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="mettreEnRealisation"/>
            <button type="submit">Lancer la réalisation</button>
        </form>
    </c:if>

    <c:if test="${commande.statut.name() == 'EN_REALISATION' || commande.statut.name() == 'RETOUCHE'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="mettreEnPret"/>
            <button type="submit">Marquer prêt</button>
        </form>
    </c:if>

    <c:if test="${commande.statut.name() == 'PRET'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="mettreEnRetouche"/>
            <button type="submit">Mettre en retouche</button>
        </form>

        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="livrer"/>
            <label>Date de livraison : <input type="date" name="dateLivraisonDefinitive" required/></label>
            <button type="submit">Valider la livraison</button>
        </form>
    </c:if>

    <c:if test="${commande.calculerResteAPayer() > 0 && commande.statut.name() != 'ANNULE' && commande.statut.name() != 'LIVRE'}">
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="encaisserSolde"/>
            <input type="number" step="0.01" name="montant" value="${commande.calculerResteAPayer()}" required/>
            <button type="submit">Encaisser un règlement</button>
        </form>
    </c:if>

    <h2>Relevés de mesures enregistrés (${commande.releves.size()})</h2>
    <ul>
        <c:forEach var="r" items="${commande.releves}">
            <li>${r.dateReleve} - <c:out value="${r.commentaire}"/> (<c:out value="${r}"/>)</li>
        </c:forEach>
    </ul>

    <c:if test="${commande.statut.name() == 'RELEVE_MESURE'}">
        <h3>Ajouter un relevé Veste</h3>
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="ajouterVeste"/>
            <input type="number" step="0.1" name="largeurDos" placeholder="Largeur dos"/>
            <input type="number" step="0.1" name="largeurEpaule" placeholder="Largeur épaule"/>
            <input type="number" step="0.1" name="longueurDeManche" placeholder="Longueur manche"/>
            <input type="number" step="0.1" name="longueurDevant" placeholder="Longueur devant"/>
            <input type="number" step="0.1" name="longueurVeste" placeholder="Longueur veste"/>
            <input type="number" step="0.1" name="tourPoitrine" placeholder="Tour poitrine"/>
            <input type="number" step="0.1" name="tourTaille" placeholder="Tour taille"/>
            <input type="number" step="0.1" name="tourCou" placeholder="Tour cou"/>
            <input type="number" step="0.1" name="tourBiceps" placeholder="Tour biceps"/>
            <input type="number" step="0.1" name="tourPoignet" placeholder="Tour poignet"/>
            <input type="number" step="0.1" name="profondeurEmanchure" placeholder="Prof. emmanchure"/>
            <input type="text" name="commentaire" placeholder="Observations"/>
            <button type="submit">Ajouter veste</button>
        </form>

        <h3>Ajouter un relevé Pantalon</h3>
        <form method="post" action="${pageContext.request.contextPath}/commandes/detail">
            <input type="hidden" name="commandeId" value="${commande.id}"/>
            <input type="hidden" name="action" value="ajouterPantalon"/>
            <input type="number" step="0.1" name="tourCeinture" placeholder="Tour ceinture"/>
            <input type="number" step="0.1" name="tourBassin" placeholder="Tour bassin"/>
            <input type="number" step="0.1" name="tourCuisse" placeholder="Tour cuisse"/>
            <input type="number" step="0.1" name="tourGenou" placeholder="Tour genou"/>
            <input type="number" step="0.1" name="tourMollet" placeholder="Tour mollet"/>
            <input type="number" step="0.1" name="longueurExterieur" placeholder="Longueur extérieur"/>
            <input type="number" step="0.1" name="longueurEntreJambe" placeholder="Longueur entrejambe"/>
            <input type="number" step="0.1" name="largeurBasPantalon" placeholder="Largeur bas"/>
            <input type="text" name="commentaire" placeholder="Observations"/>
            <button type="submit">Ajouter pantalon</button>
        </form>
    </c:if>
</body>
</html> 		