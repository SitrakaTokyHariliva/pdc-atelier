package mg.atelier.pdc.dao;

import mg.atelier.pdc.model.Client;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;


public class InMemoryClientDao implements ClientDao {

	private final Map<Long, Client> table = new HashMap<>();
	private long sequenceId = 1L;
	
	
	@Override
	public Client sauvegarder(Client client) {
		if (client == null) {
			throw new IllegalArgumentException("Impossible de sauvegarder le client");
		}
		
		if (client.getId() == null) {
			client.setId(sequenceId);
			sequenceId++;
		}
		table.put(client.getId(), client);
		return client;
	}
	
	@Override
	public Optional<Client> trouverParId(Long id){
		return Optional.ofNullable(table.get(id));
	}
	
	@Override
	public List<Client> listerTous(){
		return new ArrayList<>(table.values());
	}
	
	@Override
	public void supprimerParId(Long id) {
		table.remove(id);
	}
	

}
