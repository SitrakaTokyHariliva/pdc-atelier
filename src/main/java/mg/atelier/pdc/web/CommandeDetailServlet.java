package mg.atelier.pdc.web;

import mg.atelier.pdc.model.Commande;
import mg.atelier.pdc.model.ReleveMesureVeste;
import mg.atelier.pdc.model.ReleveMesurePantalon;
import mg.atelier.pdc.service.AtelierService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;


@WebServlet("/commandes/detail")
public class CommandeDetailServlet extends HttpServlet {

	private AtelierService service;
	
	@Override
	public void init() {
		this.service = (AtelierService) getServletContext().getAttribute("atelierService");
	}
	
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse resp)
		throws ServletException, IOException {
		String idParam = req.getParameter("id");
		if (idParam == null || idParam.isBlank()) {
			resp.sendRedirect(req.getContextPath() + "/commandes");
			return;
		}
		try {
			Long commandeId = Long.valueOf(idParam);
			Commande commande = service.trouverCommandeParId(commandeId);
			req.setAttribute("commande", commande);
			req.getRequestDispatcher("/WEB-INF/views/commande-detail.jsp").forward(req, resp);
		} catch (IllegalArgumentException e) {
			String msg = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
			resp.sendRedirect(req.getContextPath() + "/commandes?erreur=" + msg);
		}
		
	}
		
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp)
		throws IOException {
		req.setCharacterEncoding("UTF-8");
		Long commandeId = Long.valueOf(req.getParameter("commandeId"));
		String action = req.getParameter("action");
		
		try {
			switch(action) {
			case "mettreEnReleveMesure" -> service.mettreEnReleveMesure(commandeId);
			case "ajouterVeste" -> {
				ReleveMesureVeste veste = new ReleveMesureVeste(LocalDate.now(), req.getParameter("commentaire"));
				veste.setLargeurDos(lireDoubleOptionnel(req, "largeurDos"));
				veste.setLargeurEpaule(lireDoubleOptionnel(req, "largeurEpaule"));
				veste.setLongueurDeManche(lireDoubleOptionnel(req, "longueurDeManche"));
				veste.setLongueurDevant(lireDoubleOptionnel(req, "longueurDevant"));
				veste.setLongueurDeVeste(lireDoubleOptionnel(req, "longueurVeste"));
				veste.setTourDeBiceps(lireDoubleOptionnel(req, "tourBiceps"));
				veste.setTourDePoignet(lireDoubleOptionnel(req, "tourPoignet"));
				veste.setTourDeTaille(lireDoubleOptionnel(req, "tourTaille"));
				veste.setTourDuCou(lireDoubleOptionnel(req, "tourCou"));
				veste.setTourDePoitrine(lireDoubleOptionnel(req, "tourPoitrine"));
				veste.setProfondeurDEmmanchure(lireDoubleOptionnel(req, "profondeurEmanchure"));
				service.ajouterReleve(commandeId, veste);
			}
			case "ajouterPantalon" -> {
				ReleveMesurePantalon pantalon = new ReleveMesurePantalon(LocalDate.now(), req.getParameter("commentaire"));
				pantalon.setLargeurBasDePantalon(lireDoubleOptionnel(req, "largeurBasPantalon"));
				pantalon.setLongueurExterieur(lireDoubleOptionnel(req, "longueurExterieur"));
				pantalon.setLongueurEntrejambe(lireDoubleOptionnel(req, "longueurEntreJambe"));
				pantalon.setTourDeBassin(lireDoubleOptionnel(req, "tourBassin"));
				pantalon.setTourDeCeinture(lireDoubleOptionnel(req,"tourCeinture"));
				pantalon.setTourDeCuisse(lireDoubleOptionnel(req, "tourCuisse"));
				pantalon.setTourDeGenou(lireDoubleOptionnel(req, "tourGenou"));
				pantalon.setTourDeMollet(lireDoubleOptionnel(req,"tourMollet"));
				service.ajouterReleve(commandeId, pantalon);
			}
			case "mettreEnAttente" -> service.mettreEnAttente(commandeId);
			case "mettreEnRealisation" -> service.lancerRealisation(commandeId);
			case "mettreEnPret" -> service.marquerPret(commandeId);
			case "mettreEnRetouche" -> service.mettreEnRetouche(commandeId);
			case "encaisserSolde" -> {
				BigDecimal montant = new BigDecimal(req.getParameter("montant"));
				service.encaisserSoldeRestant(commandeId, montant);
			}
			case "livrer" -> {
				LocalDate dateLiv = LocalDate.parse(req.getParameter("dateLivraisonDefinitive"));
				service.marquerLivre(commandeId, dateLiv);
			}
			default -> throw new IllegalArgumentException("Action inconnue " + action);
			}  resp.sendRedirect(req.getContextPath() + "/commandes/detail?id=" + commandeId);
		} catch (IllegalArgumentException | IllegalStateException e) {
			String msg = URLEncoder.encode(e.getMessage(), StandardCharsets.UTF_8);
			resp.sendRedirect(req.getContextPath() + "/commandes/detail?id = " + msg);
		}
	} 
	
	private Double lireDoubleOptionnel(HttpServletRequest req, String nomParam) {
        String valeur = req.getParameter(nomParam);
        if (valeur == null || valeur.isBlank()) {
            return null;
        }
        return Double.valueOf(valeur.trim().replace(',', '.'));
    }

}
