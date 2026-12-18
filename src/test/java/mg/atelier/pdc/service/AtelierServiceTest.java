package mg.atelier.pdc.service;

import mg.atelier.pdc.dao.CommandeDao;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


import java.time.LocalDate;
import java.util.List;
import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mg.atelier.pdc.dao.ClientDao;
import mg.atelier.pdc.dao.InMemoryClientDao;
import mg.atelier.pdc.dao.InMemoryCommandeDao;
import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.ReleveMesureVeste;
import mg.atelier.pdc.model.StatutCommande;

public class AtelierServiceTest {

	private AtelierService service;
	
	@BeforeEach
	void initaliser() {
		ClientDao clientDao = new InMemoryClientDao();
		CommandeDao commandeDao = new InMemoryCommandeDao();
		this.service = new AtelierService(clientDao, commandeDao);
	}
	
	@Test
	void doitInscrireEtEnregistrerClientEtGenererUnId() {
		Client client = service.enregistrerClient("Rakoto", "0341234567");
		
		assertNotNull(client.getId());
		assertEquals(1L, client.getId());
		assertEquals("Rakoto", client.getNom());
	}
	
	@Test
	void doitRefuserLaCommandePourClientInexistant() {
		assertThrows(IllegalArgumentException.class, () -> {
			service.enregistrerCommande(99L, LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 31), new BigDecimal("80000.00"),new BigDecimal("50000.00"));
		});
		
	}
	
	@Test
	void parcoursCompletCommande() {
		Client client = service.enregistrerClient("Rakoto","0340000000");
		Commande commandeA = service.enregistrerCommande(client.getId(), LocalDate.of(2026, 12, 2),
				LocalDate.of(2026, 12, 25), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		
		service.mettreEnReleveMesure(commandeA.getId());
		
		ReleveMesureVeste veste = new ReleveMesureVeste(LocalDate.of(2026, 12, 2),"Veste plus large");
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
		
		service.ajouterReleve(commandeA.getId(), veste);
		service.mettreEnAttente(commandeA.getId());
		service.lancerRealisation(commandeA.getId());
		service.marquerPret(commandeA.getId());
		service.mettreEnRetouche(commandeA.getId());
		service.marquerPret(commandeA.getId());
		service.encaisserSoldeRestant(commandeA.getId(), new BigDecimal("60000.00"));
		
		Commande commandeTermine = service.marquerLivre(commandeA.getId(), LocalDate.of(2027, 1, 1));
		
		
		assertEquals(StatutCommande.LIVRE,commandeTermine.getStatut());
		assertEquals(0, BigDecimal.ZERO.compareTo(commandeTermine.calculerResteAPayer()));
		assertEquals(LocalDate.of(2027, 1, 1), commandeTermine.getDateLivraisonDefinitive());
	}
	
	@Test
	void doitRefuserLeclientVide() {
		assertThrows(IllegalArgumentException.class, () -> {
		service.enregistrerClient("     ", "0321234567");
		});
	}
	
	@Test
	void filtrerClient() {
		Client clientA = service.enregistrerClient("Rakoto","0340000000");
		Client clientB = service.enregistrerClient("Jean","0340000000");
		
		Commande commandeA = service.enregistrerCommande(clientA.getId(), LocalDate.of(2026, 12, 2),
				LocalDate.of(2026, 12, 25), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		
		Commande commandeB = service.enregistrerCommande(clientB.getId(), LocalDate.of(2026, 12, 2),
				LocalDate.of(2026, 12, 30), new BigDecimal("90000.00"), new BigDecimal("30000.00"));
		
		List<Commande> commandeClient = service.listeCommandeClient(clientA.getId());
		
		assertEquals(1, commandeClient.size());
		assertEquals(commandeA.getId(), commandeClient.get(0).getId());
	}
}
