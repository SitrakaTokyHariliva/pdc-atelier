package mg.atelier.pdc.web;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.ServletException;
import mg.atelier.pdc.model.StatutCommande;
import mg.atelier.pdc.service.AtelierService;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

@WebServlet("/commandes")
public class CommandeServlet extends HttpServlet{

	private AtelierService service;
	
	@Override
	public void init() {
		this.service = (AtelierService) getServletContext().getAttribute("atelierService");
	}
	
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException {
			String statutParam = req.getParameter("statut");
			if (statutParam != null && !statutParam.isBlank()) {
				req.setAttribute("commandes", service.listeCommandeStatut(StatutCommande.valueOf(statutParam)));
			} else {
				req.setAttribute("commandes", service.listerCommandeTous());
			}
			
			req.setAttribute("clients", service.listerClientTous());
			req.setAttribute("statuts", StatutCommande.values());
			
			req.getRequestDispatcher("/WEB-INF/views/commandes.jsp").forward(req, resp);
		}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
		throws IOException {
			req.setCharacterEncoding("UTF-8");
			String action = req.getParameter("action");
			
			try {
				if ("enregistrerClient".equals(action)) {
					service.enregistrerClient(req.getParameter("nom"), req.getParameter("telephone"));
				} else if ("creerCommande".equals(action)) {
					Long clientId = Long.valueOf(req.getParameter("clientId"));
					LocalDate dateCommande = LocalDate.parse(req.getParameter("dateCommande"));
					LocalDate dateLivraisonPrevue = LocalDate.parse(req.getParameter("dateLivraisonPrevue"));
					BigDecimal montantTotal = new BigDecimal(req.getParameter("montantTotal"));
					BigDecimal acompteVerse = new BigDecimal(req.getParameter("acompteVerse"));
					service.enregistrerCommande(clientId, dateCommande, dateLivraisonPrevue, montantTotal, acompteVerse);
				}  
				resp.sendRedirect(req.getContextPath() + "/commandes");
			} catch (IllegalArgumentException | IllegalStateException e) {
				String msg = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
				resp.sendRedirect(req.getContextPath() + "/commandes?erreur=" + msg);
			}
	}
	

}
