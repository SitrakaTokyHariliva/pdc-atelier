package mg.atelier.pdc.service;

import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.ReleveMesure;
import mg.atelier.pdc.model.StatutCommande;
import mg.atelier.pdc.dao.ClientDao;
import mg.atelier.pdc.dao.CommandeDao;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public class AtelierService {
	
	private final ClientDao clientDao;
	private final CommandeDao commandeDao;
	
	
	public AtelierService(ClientDao clientDao, CommandeDao commandeDao) {
		this.clientDao = clientDao;
		this.commandeDao = commandeDao;
	}
	//Service Client
	public Client trouverClientParId(Long clientId) {
		if(clientId == null) {
			throw new IllegalArgumentException("L'identifiant du client est obligatoire");
		}
		return clientDao.trouverParId(clientId).orElseThrow(() -> new IllegalArgumentException("Client introuvable"));
	}
	

	
	public List<Client> listerClientTous(){
		return clientDao.listerTous();
	}
	
	
	public Client enregistrerClient(String nomComplet, String telephone) {
		if (nomComplet == null || nomComplet.isBlank()) {
			throw new IllegalArgumentException("Le nom du client est obligatoire");
		}
		if (telephone == null || telephone.isBlank()) {
			throw new IllegalArgumentException("Le numero de telephone est obligatoire");
		}
		Client nouveau = new Client(nomComplet.trim(), telephone.trim());
		return clientDao.sauvegarder(nouveau);
	}
	
	public void supprimerClient(Long clientId) {
		clientDao.supprimerParId(clientId);
	}
	
//Service command
	
	public Commande enregistrerCommande(Long clientId , LocalDate dateCommande, LocalDate dateLivraisonPrevue, BigDecimal montantTotal, BigDecimal acompteVerse) {
		Client client  = this.trouverClientParId(clientId);
		
		Commande commande = new Commande(client,dateCommande, dateLivraisonPrevue, montantTotal, acompteVerse);
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande mettreEnReleveMesure(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.mettreReleveMesure();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande ajouterReleve(Long commandeId, ReleveMesure mesure) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		if (mesure == null) {
			throw new IllegalArgumentException("Les mesures sont obligatoires");
		}
		commande.ajouterReleve(mesure);
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande mettreEnAttente(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		commande.mettreEnAttente();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande lancerRealisation(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.lancerRealisation();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande marquerPret(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.marquerPret();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande mettreEnRetouche(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.marquerRetouche();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande mettreEnAnnule(Long commandeId) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.annuler();
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande encaisserSoldeRestant(Long commandeId, BigDecimal montantRestant) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.encaisserSoldeRestant(montantRestant);
		
		return commandeDao.sauvegarder(commande);
		
	}
	
	public Commande marquerLivre(Long commandeId, LocalDate dateLivraisonDefinitive) {
		Commande commande = this.trouverCommandeParId(commandeId);
		
		commande.marquerLivre(dateLivraisonDefinitive);
		
		return commandeDao.sauvegarder(commande);
	}
	
	public Commande trouverCommandeParId(Long commandeId) {
		if(commandeId == null) {
			throw new IllegalArgumentException("L'identifiant de la commande est obligatoire");
		}
		return commandeDao.trouverParId(commandeId).orElseThrow(() -> new IllegalArgumentException("Commande introuvable"));
	}
	
	public List<Commande> listerCommandeTous(){
		return commandeDao.listerTous();
	}
	
	public List<Commande> listeCommandeDateLivraisonPrevue(LocalDate dateLivraisonPrevue){
		if(dateLivraisonPrevue == null) {
			throw new IllegalArgumentException("La date de livraison prevue est obligatoire");
		}
		return commandeDao.listerParDatePrevueLivraison(dateLivraisonPrevue);
	}
	
	public List<Commande> listeCommandeDateLivraisonEffective(LocalDate dateLivraisonEffective){
		if(dateLivraisonEffective == null) {
			throw new IllegalArgumentException("La date de livraison definitive est obligatoire");
		}
		return commandeDao.listerParDateLivraisonDefinitive(dateLivraisonEffective);
	}
	
	public List<Commande> listeCommandeClient(Long idClient){
		Client client = this.trouverClientParId(idClient);
		
		return commandeDao.listerParClient(client.getId());
	}
	
	public List<Commande> listeCommandeStatut(StatutCommande statut){
		if (statut == null) {
			throw new IllegalArgumentException("Le statut est obligatoire");
		}
		return commandeDao.listerParStatut(statut);
	}
	
	public void supprimerCommande(Long commandeId) {
		commandeDao.supprimerParId(commandeId);
	}
	
}
