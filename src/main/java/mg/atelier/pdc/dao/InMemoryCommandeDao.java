package mg.atelier.pdc.dao;

import java.time.LocalDate;
import java.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.StatutCommande;

public class InMemoryCommandeDao implements CommandeDao{

	private final Map<Long, Commande> table = new HashMap<>();
	private long sequenceId = 1L;	
	
	@Override
	public Commande sauvegarder(Commande commande) {
		if (commande == null ) {
			throw new IllegalArgumentException("Impossible de sauvegarder la commande");
		}
		if (commande.getId() == null) {
			commande.setId(sequenceId);
			sequenceId++;
		}
		table.put(commande.getId(), commande);
		return commande;
	}

	@Override
	public Optional<Commande> trouverParId(Long id) {
		return Optional.ofNullable(table.get(id));
	}

	@Override
	public List<Commande> listerTous() {
		return new ArrayList<>(table.values());
	}

	@Override
	public List<Commande> listerParClient(Long clientId) {
		List<Commande> commandeClient = new ArrayList<>();
		for (Commande c: table.values()) {
			if (c.getClient() != null && Objects.equals(c.getClient().getId(), clientId)) {
				commandeClient.add(c);
			}
		}
		return commandeClient;
	}

	@Override
	public List<Commande> listerParStatut(StatutCommande statut) {
		List<Commande> commandeStatut = new ArrayList<>();
		for (Commande c: table.values()) {
			if (Objects.equals(statut, c.getStatut())) {
				commandeStatut.add(c);
			}
		}
		return commandeStatut;
	}

	@Override
	public void supprimerParId(Long id) {
		table.remove(id);
		
	}

	@Override
	public List<Commande> listerParDateCommande(LocalDate dateCommande) {
		List<Commande> commandeDate = new ArrayList<>();
		for (Commande c: table.values()) {
			if (Objects.equals(c.getDateCommande(), dateCommande)) {
				commandeDate.add(c);
			}
		}
		return commandeDate;
	}

	@Override
	public List<Commande> listerParDatePrevueLivraison(LocalDate datePrevueLivraison) {
		List<Commande> commandeDateLivraisonPrevue = new ArrayList<>();
		for (Commande c: table.values()) {
			if (Objects.equals(c.getDateLivraisonPrevue(), datePrevueLivraison)) {
				commandeDateLivraisonPrevue.add(c);
			}
		}
		return commandeDateLivraisonPrevue;
	}

	@Override
	public List<Commande> listerParDateLivraisonDefinitive(LocalDate dateLivraisonDefinitive) {
		List<Commande> commandeDateDefinitif = new ArrayList<>();
		for (Commande c: table.values()) {
			if (Objects.equals(c.getDateLivraisonDefinitive(), dateLivraisonDefinitive)) {
				commandeDateDefinitif.add(c);
			}
		}
		return commandeDateDefinitif;
	}

}
