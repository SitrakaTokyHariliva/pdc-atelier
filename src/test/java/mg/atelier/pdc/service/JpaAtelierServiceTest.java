package mg.atelier.pdc.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import mg.atelier.pdc.dao.JpaClientDao;
import mg.atelier.pdc.dao.JpaCommandeDao;
import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.ReleveMesureVeste;
import mg.atelier.pdc.model.StatutCommande;

class JpaAtelierServiceTest {

	private EntityManagerFactory emf;
	private AtelierService service;
	
	@BeforeEach
	void initialiserBaseSql() {
		this.emf = Persistence.createEntityManagerFactory("atelier-test-pu");
		
		this.service = new AtelierService(new JpaClientDao(emf), new JpaCommandeDao(emf));
	}
	
	@AfterEach
	void fermerBaseSQL() {
		if(this.emf != null && this.emf.isOpen()) {
			this.emf.close();
		}
	}
	
	
	@Test
	void doitPersisterCycleCompletEtFiltrerParDateLivraisonEnJpql() {
		Client client = service.enregistrerClient("Rabe", "0341234567");
		Commande commande = service.enregistrerCommande(client.getId(), LocalDate.of(2026, 12, 16), LocalDate.of(2026, 12, 31), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		
		service.mettreEnReleveMesure(commande.getId());
		
		ReleveMesureVeste veste = new ReleveMesureVeste(LocalDate.of(2026, 12, 16),"Veste plus large");
		veste.setLargeurDos(65.0);
		veste.setLargeurEpaule(40.2);
		veste.setLongueurDeManche(48.2);
		veste.setLongueurDevant(60.0);
		veste.setProfondeurDEmmanchure(15.2);
		veste.setTourDeBiceps(25.2);
		veste.setTourDePoignet(14.7);
		veste.setTourDePoitrine(80.3);
		veste.setTourDeTaille(40.6);
		veste.setTourDuCou(18.3);
		
		service.ajouterReleve(commande.getId(), veste);
		service.mettreEnAttente(commande.getId());
		service.lancerRealisation(commande.getId());
		service.marquerPret(commande.getId());
		service.mettreEnRetouche(commande.getId());
		service.marquerPret(commande.getId());
		service.encaisserSoldeRestant(commande.getId(), new BigDecimal("60000.00"));
		
		Commande commandeTermine = service.marquerLivre(commande.getId(), LocalDate.of(2027, 1, 1));
		
		assertEquals(StatutCommande.LIVRE, commandeTermine.getStatut());
		
		List<Commande> livreJour = service.listeCommandeDateLivraisonEffective(LocalDate.of(2027, 1, 1));
		assertEquals(1, livreJour.size());
		assertEquals(commandeTermine.getId(), livreJour.get(0).getId());
	}
}
