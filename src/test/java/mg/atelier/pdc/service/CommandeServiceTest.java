package mg.atelier.pdc.service;

import mg.atelier.pdc.dao.CommandeDao;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


import java.time.LocalDate;
import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import mg.atelier.pdc.dao.ClientDao;
import mg.atelier.pdc.dao.InMemoryClientDao;
import mg.atelier.pdc.dao.InMemoryCommandeDao;
import mg.atelier.pdc.model.Client;

public class CommandeServiceTest {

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
			service.enregistrerCommande(99L, LocalDate.of(2026, 12, 18), LocalDate.of(2026, 12, 31), new BigDecimal("80.000"),new BigDecimal("50.000"));
		});
		
		
	}

}
