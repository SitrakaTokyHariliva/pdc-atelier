package mg.atelier.pdc.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Commande {

	private Long id;
	private Client client;
	private List<ReleveMesure> releves = new ArrayList<>();
	private LocalDate dateCommande;
	private LocalDate dateLivraisonPrevue;
	private BigDecimal montantTotal;
	private BigDecimal acompteVerse;
	private StatutCommande statut;
	
	
	public Commande() {
		this.statut = StatutCommande.ENREGISTREMENT;
		this.montantTotal = BigDecimal.ZERO;
		this.acompteVerse = BigDecimal.ZERO;
	}
	
	public Commande(Client client, LocalDate dateCommande, LocalDate dateLivraisonPrevue, BigDecimal montantTotal, BigDecimal acompteVerse) {
		if (client == null || dateCommande == null || dateLivraisonPrevue == null
                || montantTotal == null || acompteVerse == null) {
            throw new IllegalArgumentException("Aucun parametre obligatoire de la commande ne peut etre null.");
		}
		if (dateLivraisonPrevue.isBefore(dateCommande)) {
			throw new IllegalArgumentException("La date de livraison ne peut pas etre avant la date de commande");
		}
		if (montantTotal.compareTo(BigDecimal.ZERO) < 0 || acompteVerse.compareTo(montantTotal) > 0 || acompteVerse.compareTo(BigDecimal.ZERO) <0) {
			throw new IllegalArgumentException("Montants financiers incoherents");
		}
		
		this.client = client;
		this.dateCommande = dateCommande;
		this.dateLivraisonPrevue = dateLivraisonPrevue;
		this.montantTotal = montantTotal;
		this.acompteVerse = acompteVerse;
		this.statut = StatutCommande.ENREGISTREMENT;
		
	}
	
	public void ajouterReleve(ReleveMesure releve) {
		if (releve == null) {
			throw new IllegalArgumentException("Le releve de mesure ne peut pas etre nul");
		}
		this.releves.add(releve);
	}
	
	public BigDecimal calculerResteAPayer() {
		return this.montantTotal.subtract(this.acompteVerse);
	}
	
	public void mettreEnAttente() {
		if (this.releves.isEmpty()) {
			throw new IllegalStateException("Impossible de lancer la fabrication sans aucune mesure prise");
		}
		this.statut = StatutCommande.EN_ATTENTE;
		
	}
	
	public void lancerRealisation() {
		if (this.statut != StatutCommande.EN_ATTENTE) {
			throw new IllegalStateException("Seul une commande en attente peut passer en realisation");
		}
		
		this.statut = StatutCommande.EN_REALISATION;
	}
	
	public void marquerLivre() {
		if (this.statut != StatutCommande.PRET) {
			throw new IllegalStateException("Une commande doit etre PRET avant d'etre remise");
		}
		
		if (this.calculerResteAPayer().compareTo(BigDecimal.ZERO) > 0 ) {
			throw new IllegalStateException("Le solde n'est pas entierement regle.");
		}
		this.statut = StatutCommande.LIVRE;
	}
	
	public void annuler() {
		if (this.statut == StatutCommande.LIVRE) {
			throw new IllegalStateException("Impossible d'annuler une commande deja livre");
		}
		this.statut = StatutCommande.ANNULE;
	}
	
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public List<ReleveMesure> getReleves() {
		return Collections.unmodifiableList(this.releves);
	}

	public void setReleves(List<ReleveMesure> releves) {
		this.releves = releves;
	}

	public LocalDate getDateCommande() {
		return dateCommande;
	}

	public void setDateCommande(LocalDate dateCommande) {
		this.dateCommande = dateCommande;
	}

	public LocalDate getDateLivraisonPrevue() {
		return dateLivraisonPrevue;
	}

	public void setDateLivraisonPrevue(LocalDate dateLivraisonPrevue) {
		this.dateLivraisonPrevue = dateLivraisonPrevue;
	}

	public BigDecimal getMontantTotal() {
		return montantTotal;
	}

	public void setMontantTotal(BigDecimal montantTotal) {
		this.montantTotal = montantTotal;
	}

	public BigDecimal getAcompteVerse() {
		return acompteVerse;
	}

	public void setAcompteVerse(BigDecimal acompteVerse) {
		this.acompteVerse = acompteVerse;
	}

	public StatutCommande getStatut() {
		return statut;
	}

	public void setStatut(StatutCommande statut) {
		this.statut = statut;
	}

	@Override
	public String toString() {
		return "Commande [id=" + id + ", client=" + client + ", releves=" + releves + ", dateCommande=" + dateCommande
				+ ", dateLivraisonPrevue=" + dateLivraisonPrevue + ", montantTotal=" + montantTotal + ", acompteVerse="
				+ acompteVerse + ", statut=" + statut + "]";
	}
	
	
	

}
