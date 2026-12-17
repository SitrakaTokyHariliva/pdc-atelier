package mg.atelier.pdc.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.time.LocalDate;

class CommandeTest {

	@Test
	void doitCalculerCorrectementLeResteAPayer() {
		Client client = new Client("Rakoto","0340000000");
		Commande commandeA = new Commande(client, LocalDate.of(2026, 12, 2),
				LocalDate.of(2026, 12, 25), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		
		BigDecimal reste = commandeA.calculerResteAPayer();
		
		assertEquals(0, new BigDecimal("60000.00").compareTo(reste));
	}
	
	@Test
	void doitRefuserUnAcompteSuperieurAuMontantTotal() {
		Client client = new Client("Pierre","0370200000");
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Commande(client, LocalDate.of(2026, 12, 6),
			LocalDate.of(2026, 12, 13), new BigDecimal("10000.00"), new BigDecimal("20000.00"));
		});
	}
	
	@Test
	void doitRefuserLaDateAnterieurACommande() {
		Client client = new Client("Jean","0381234567");
		assertThrows(IllegalArgumentException.class, () -> {
			new Commande(client, LocalDate.of(2026,12,5), LocalDate.of(2026, 5, 12), new BigDecimal("10000.00"), new BigDecimal("5000.00")
				);
		});
	}
	
	@Test
	void doitRefuserAccompteNegatif() {
		Client client = new Client("Pierre","0370200000");
		
		assertThrows(IllegalArgumentException.class, () -> {
			new Commande(client, LocalDate.of(2026, 12, 6),
			LocalDate.of(2026, 12, 13), new BigDecimal("10000.00"), new BigDecimal("-10000.00"));
		});
	}
	
	@Test
	void doitAjouterDesRelevesPolymorphesEtLancerRealisation() {
		Client client = new Client("Rakoto","0340000000");
		Commande commandeA = new Commande(client, LocalDate.of(2026, 12, 2),
				LocalDate.of(2026, 12, 25), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		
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
		
		ReleveMesurePantalon pantalon = new ReleveMesurePantalon(LocalDate.of(2026, 12, 2), "Pantalon serré");
		pantalon.setLargeurBasDePantalon(70.4);
		pantalon.setLongueurEntrejambe(18.3);
		pantalon.setLongueurExterieur(72.0);
		pantalon.setTourDeBassin(38.3);
		pantalon.setTourDeCeinture(39.4);
		pantalon.setTourDeCuisse(23.5);
		pantalon.setTourDeGenou(12.4);
		pantalon.setTourDeMollet(18.0);

		commandeA.ajouterReleve(pantalon);
		commandeA.ajouterReleve(veste);
		commandeA.mettreReleveMesure();
		commandeA.mettreEnAttente();
		commandeA.lancerRealisation();
		commandeA.marquerPret();
		commandeA.encaisserSoldeRestant(new BigDecimal("60000.00"));
		commandeA.marquerLivre(LocalDate.of(2026, 12, 31));
		
		assertEquals(2, commandeA.getReleves().size());
		assertEquals("PANTALON", commandeA.getReleves().get(0).getCategorie());
		assertEquals("VESTE", commandeA.getReleves().get(1).getCategorie());
		assertEquals(StatutCommande.LIVRE, commandeA.getStatut());
		
	}
	
	

}
