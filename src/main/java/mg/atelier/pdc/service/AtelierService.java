package mg.atelier.pdc.service;

import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.dao.ClientDao;
import mg.atelier.pdc.dao.CommandeDao;
import java.math.BigDecimal;
import java.time.LocalDate;

public class AtelierService {
	
	private final ClientDao clientDao;
	private final CommandeDao commandeDao;
	
	
	public AtelierService(ClientDao clientDao, CommandeDao commandeDao) {
		this.clientDao = clientDao;
		this.commandeDao = commandeDao;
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
	public Commande enregistrerCommande(Long clientId , LocalDate dateCommande, LocalDate dateLivraisonPrevue, BigDecimal montantTotal, BigDecimal acompteVerse) {
		Client client  = clientDao.trouverParId(clientId).orElseThrow(() -> new IllegalArgumentException("Client introuvable pour l'id : " + clientId));
		
		Commande commande = new Commande(client,dateCommande, dateLivraisonPrevue, montantTotal, acompteVerse);
		return commandeDao.sauvegarder(commande);
	}
	

}
