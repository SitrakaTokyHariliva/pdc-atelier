package mg.atelier.pdc.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;


import mg.atelier.pdc.model.Client;

public class JpaClientDao implements ClientDao{

	private final EntityManagerFactory emf;
	
	public JpaClientDao(EntityManagerFactory emf) {
		this.emf = emf;
	}

	@Override
	public Client sauvegarder(Client client) {
		if (client  == null) {
			throw new IllegalArgumentException("Impossible de sauvegarder un client null");
		}
		try (EntityManager em = emf.createEntityManager()){
			EntityTransaction tx = em.getTransaction();
			try {
				tx.begin();
				Client resultat;
				if (client.getId() == null) {
					em.persist(client);
					resultat = client;
				} else {
					resultat = em.merge(client);
				}
				tx.commit();
				return resultat;
			} catch (RuntimeException e) {
				if(tx.isActive()) {
					tx.rollback();
				} throw e;
			}
		}
	}

	@Override
	public Optional<Client> trouverParId(Long id) {
		try (EntityManager em = emf.createEntityManager()){
			return Optional.ofNullable(em.find(Client.class, id));
		}
	}

	@Override
	public List<Client> listerTous() {
		try (EntityManager em = emf.createEntityManager()){
			return em.createQuery("SELECT e FROM Client e", Client.class).getResultList();
		}
	}

	@Override
	public void supprimerParId(Long id) {
		try (EntityManager em = emf.createEntityManager()){
			EntityTransaction tx = em.getTransaction();
			try {
				tx.begin();
				Client cible = em.find(Client.class, id);
				if (cible != null) {
					em.remove(cible);
				}
				tx.commit();
			} catch (RuntimeException e) {
				if (tx.isActive()) {
					tx.rollback();
				}
				throw e;
			}
		}
		
	}

}
