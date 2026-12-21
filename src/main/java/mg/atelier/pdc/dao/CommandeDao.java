package mg.atelier.pdc.dao;

import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.StatutCommande;

import java.util.List;
import java.util.Optional;
import java.time.LocalDate;


public interface CommandeDao {
	
	Commande sauvegarder(Commande commande);
	
	Optional<Commande> trouverParId(Long id);
	
	List<Commande> listerTous();
	
	List<Commande> listerParClient(Long clientId);
	List<Commande> listerParStatut(StatutCommande statut);
	List<Commande> listerParDateCommande(LocalDate dateCommande);
	List<Commande> listerParDatePrevueLivraison(LocalDate datePrevueLivraison);
	List<Commande> listerParDateLivraisonDefinitive(LocalDate dateLivraisonDefinitive);
	
	void supprimerParId(Long id);
}
