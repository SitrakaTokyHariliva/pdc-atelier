package mg.atelier.pdc.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "commandes")
public class Commande {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@ManyToOne(optional = false)
	@JoinColumn(name = "client_id", nullable = false)
	private Client client;
	
	@OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
	@JoinColumn(name = "commande_id")
	private List<ReleveMesure> releves = new ArrayList<>();
	
	@Column(nullable = false)
	private LocalDate dateCommande;
	
	@Column(nullable = false)
	private LocalDate dateLivraisonPrevue;
	
	private LocalDate dateLivraisonDefinitive;
	
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal montantTotal;
	
	@Column(nullable = false, precision = 12, scale = 2)
	private BigDecimal acompteVerse;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 30)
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
	
	public void encaisserSoldeRestant(BigDecimal montant) {
		if (montant == null || montant.compareTo(BigDecimal.ZERO) <= 0) {
			throw new IllegalArgumentException("Montant financier incoherent");
		}
		
		if (this.calculerResteAPayer().compareTo(montant) !=0 ) {
			throw new IllegalArgumentException("Le montant doit exactement correspondre au solde restant");
		}
		this.acompteVerse = this.acompteVerse.add(montant);
	}
	
	public void mettreReleveMesure() {
		if (this.client == null || this.statut != StatutCommande.ENREGISTREMENT) {
			throw new IllegalStateException("Impossible de passer au releve mesure sans client enregistre");
		}
		this.statut = StatutCommande.RELEVE_MESURE; 
	}
	
	public void mettreEnAttente() {
		if (this.releves.isEmpty()) {
			throw new IllegalStateException("Impossible de lancer la fabrication sans aucune mesure prise");
		}
		if (this.statut != StatutCommande.RELEVE_MESURE) {
			throw new IllegalStateException("Seul une commande en releve mesure peut passer en attente");
		}
		
		this.statut = StatutCommande.EN_ATTENTE;
		
	}
	
	public void lancerRealisation() {
		if (this.statut != StatutCommande.EN_ATTENTE) {
			throw new IllegalStateException("Seul une commande en attente peut passer en realisation");
		}
		
		this.statut = StatutCommande.EN_REALISATION;
	}
	
	public void marquerPret() {
		if (this.statut != StatutCommande.EN_REALISATION && this.statut != StatutCommande.RETOUCHE) {
			throw new IllegalStateException("Seul une commande en realisation ou en retouche peut etre en pret");
		}
		this.statut = StatutCommande.PRET;
	}
	
	public void marquerRetouche() {
		if (this.statut != StatutCommande.PRET) {
			throw new IllegalStateException("Seul une commande prete peut etre retouchee");
		}
		this.statut = StatutCommande.RETOUCHE;
	}
	
	public void marquerLivre(LocalDate dateLivraisonDefinitive) {
		if(dateLivraisonDefinitive == null) {
			throw new IllegalArgumentException("Impossible d'enregistrer la livraison sans date");
		}
		
		
		if (this.statut != StatutCommande.PRET) {
			throw new IllegalStateException("Une commande doit etre PRET avant d'etre remise");
		}
		
		if (this.calculerResteAPayer().compareTo(BigDecimal.ZERO) > 0 ) {
			throw new IllegalStateException("Le solde n'est pas entierement regle.");
		}
		
		if (dateLivraisonDefinitive.isBefore(this.dateCommande)) {
			throw new IllegalStateException("La date de livraison définitive ne peut pas procéder la date de commande");
		}
		
		this.statut = StatutCommande.LIVRE;
		this.dateLivraisonDefinitive = dateLivraisonDefinitive;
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

	public LocalDate getDateLivraisonDefinitive() {
		return dateLivraisonDefinitive;
	}

	public void setDateLivraisonDefinitive(LocalDate dateLivraisonDefinitive) {
		this.dateLivraisonDefinitive = dateLivraisonDefinitive;
	}

	@Override
	public String toString() {
		return "Commande [id=" + id + ", client=" + client + ", releves=" + releves + ", dateCommande=" + dateCommande
				+ ", dateLivraisonPrevue=" + dateLivraisonPrevue + ", dateLivraisonDefinitive="
				+ dateLivraisonDefinitive + ", montantTotal=" + montantTotal + ", acompteVerse=" + acompteVerse
				+ ", statut=" + statut + "]";
	}
	
}
