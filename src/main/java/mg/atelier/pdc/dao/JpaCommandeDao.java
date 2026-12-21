package mg.atelier.pdc.dao;


import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.StatutCommande;


public class JpaCommandeDao implements CommandeDao{

	private final EntityManagerFactory emf;
	
	public JpaCommandeDao(EntityManagerFactory emf) {
		this.emf = emf;
	}

	@Override
	public Commande sauvegarder(Commande commande) {
		if (commande == null) {
			throw new IllegalArgumentException("Impossible de sauvegarder une commande null");
		}
		
		try (EntityManager em = emf.createEntityManager()) {
			EntityTransaction tx = em.getTransaction();
			try {
				tx.begin();
				Commande resultat;
				if (commande.getId() == null) {
					em.persist(commande);
					resultat = commande;
				} else {
					resultat = em.merge(commande);
				}
				tx.commit();
				return resultat;
			} catch (RuntimeException e) {
				if (tx.isActive()) {
					tx.rollback();
				}
				throw e;
			}
		}
	}

	@Override
	public Optional<Commande> trouverParId(Long id) {
		try (EntityManager em = emf.createEntityManager()) {
			return Optional.ofNullable(em.find(Commande.class, id));
		}
	}

	@Override
	public List<Commande> listerTous() {
		try (EntityManager em = emf.createEntityManager()) {
			return em.createQuery("SELECT e FROM Commande e", Commande.class).getResultList();
		}
	}

	@Override
	public List<Commande> listerParClient(Long clientId) {
		try (EntityManager em = emf.createEntityManager()) {
			return em.createQuery("SELECT e FROM Commande e WHERE e.client.id = :clientId", Commande.class).setParameter("clientId", clientId).getResultList();
		}
	}

	@Override
	public List<Commande> listerParStatut(StatutCommande statut) {
		try (EntityManager em = emf.createEntityManager()) {
			return em.createQuery("SELECT e FROM Commande e WHERE e.statut = :statut", Commande.class).setParameter("statut", statut).getResultList();
		}
	}

	@Override
	public List<Commande> listerParDateCommande(LocalDate dateCommande) {
		try (EntityManager em = emf.createEntityManager()){
			return em.createQuery("SELECT e FROM Commande e WHERE e.dateCommande = :dateCommande", Commande.class).setParameter("dateCommande", dateCommande).getResultList();
		}
	}

	@Override
	public List<Commande> listerParDatePrevueLivraison(LocalDate datePrevueLivraison) {
		try (EntityManager em = emf.createEntityManager()){
			return em.createQuery("SELECT e FROM Commande e WHERE e.dateLivraisonPrevue = :datePrevueLivraison", Commande.class).setParameter("datePrevueLivraison", datePrevueLivraison).getResultList();
		}
	}

	@Override
	public List<Commande> listerParDateLivraisonDefinitive(LocalDate dateLivraisonDefinitive) {
		try (EntityManager em = emf.createEntityManager()){
			return em.createQuery("SELECT e FROM Commande e WHERE e.dateLivraisonDefinitive = :dateLivraisonDefinitive", Commande.class).setParameter("dateLivraisonDefinitive", dateLivraisonDefinitive).getResultList();
		}
	}

	@Override
	public void supprimerParId(Long id) {
		try (EntityManager em = emf.createEntityManager()){
			EntityTransaction tx = em.getTransaction();
			try {
				tx.begin();
				Commande cible = em.find(Commande.class, id);
				if (cible !=null) {
					em.remove(cible);
				}
				tx.commit();
			} catch (RuntimeException e) {
				if(tx.isActive()) {
					tx.rollback();
				}
				throw e;
			} 
		}
		
	}

}
