package mg.atelier.pdc.web;

import mg.atelier.pdc.dao.JpaClientDao;
import mg.atelier.pdc.dao.JpaCommandeDao;
import mg.atelier.pdc.model.Client;
import mg.atelier.pdc.service.AtelierService;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

import java.math.BigDecimal;
import java.time.LocalDate;


@WebListener
public class AtelierContextListener implements ServletContextListener{

	private EntityManagerFactory emf;
	
	@Override
	public void contextInitialized(ServletContextEvent sce) {
		this.emf = Persistence.createEntityManagerFactory("atelier-prod-pu");
		AtelierService  service = new AtelierService(new JpaClientDao(emf), new JpaCommandeDao(emf));
		
		if (service.listerClientTous().isEmpty()) {
			Client demo = service.enregistrerClient("Rakoto", "0341234567");
			service.enregistrerCommande(demo.getId(), LocalDate.of(2026, 12, 2),
					LocalDate.of(2026, 12, 25), new BigDecimal("120000.00"), new BigDecimal("60000.00"));
		}
		sce.getServletContext().setAttribute("atelierService", service);
		
	}
	
	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		if (this.emf != null && this.emf.isOpen()) {
			this.emf.close();
		}
	}
		
}