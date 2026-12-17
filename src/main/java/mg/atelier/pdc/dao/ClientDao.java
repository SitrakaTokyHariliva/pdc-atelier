package mg.atelier.pdc.dao;

import mg.atelier.pdc.model.Client;

import java.util.List;
import java.util.Optional;

public interface ClientDao {

	Client sauvegarder(Client client);
	Optional<Client> trouverParId(Long id);
	List<Client> listerTous();
	
	void supprimerParId(Long id);
}
