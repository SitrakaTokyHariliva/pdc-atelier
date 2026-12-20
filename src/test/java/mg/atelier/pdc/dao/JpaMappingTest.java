package mg.atelier.pdc.dao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.ReleveMesurePantalon;
import mg.atelier.pdc.model.ReleveMesureVeste;

class JpaMappingTest {

	@Test
	void doitGenererLaTableSQL() {
		try (EntityManagerFactory emf = Persistence.createEntityManagerFactory("atelier-test-pu");
			     EntityManager em = emf.createEntityManager()) {

			    Client client = new Client("Rabe", "0340011122");
			    Commande commandeInitial = new Commande(client, LocalDate.of(2026, 12, 12), LocalDate.of(2026, 12, 18), new BigDecimal("200000.00"), new BigDecimal("100000.00"));
			    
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
				
				commandeInitial.ajouterReleve(veste);
				
				ReleveMesurePantalon pantalon = new ReleveMesurePantalon(LocalDate.of(2026, 12, 2), "Pantalon serré");
				pantalon.setLargeurBasDePantalon(70.4);
				pantalon.setLongueurEntrejambe(18.3);
				pantalon.setLongueurExterieur(72.0);
				pantalon.setTourDeBassin(38.3);
				pantalon.setTourDeCeinture(39.4);
				pantalon.setTourDeCuisse(23.5);
				pantalon.setTourDeGenou(12.4);
				pantalon.setTourDeMollet(18.0);
				
				commandeInitial.ajouterReleve(pantalon);
			    
			    em.getTransaction().begin();
			    em.persist(client);
			    em.persist(commandeInitial);
			    em.getTransaction().commit();

			    em.clear(); 
			    
			    Commande commandeRelu = em.find(Commande.class, commandeInitial.getId());
			    assertNotNull(commandeRelu);
			    
			    assertTrue(commandeInitial != commandeRelu);
			    assertEquals("Rabe", commandeRelu.getClient().getNom());
			    assertEquals(2, commandeRelu.getReleves().size());
			}
	}

}
