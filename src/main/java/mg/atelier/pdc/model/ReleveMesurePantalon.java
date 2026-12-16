package mg.atelier.pdc.model;

public class ReleveMesurePantalon extends ReleveMesure {
	
	private Double tourDeCeinture;
	private Double tourDeBassin;
	private Double longueurExterieur;
	private Double longueurEntrejambe;
	private Double fourche;
	private Double tourDeCuisse;
	private Double tourDeGenou;
	private Double tourDeMollet;
	private Double largeurBasDePantalon;
	
	
	public ReleveMesurePantalon() {
		
	}


	public ReleveMesurePantalon(Double tourDeCeinture, Double tourDeBassin, Double longueurExterieur,
			Double longueurEntrejambe, Double fourche, Double tourDeCuisse, Double tourDeGenou, Double tourDeMollet,
			Double largeurBasDePantalon) {
		super();
		this.tourDeCeinture = tourDeCeinture;
		this.tourDeBassin = tourDeBassin;
		this.longueurExterieur = longueurExterieur;
		this.longueurEntrejambe = longueurEntrejambe;
		this.fourche = fourche;
		this.tourDeCuisse = tourDeCuisse;
		this.tourDeGenou = tourDeGenou;
		this.tourDeMollet = tourDeMollet;
		this.largeurBasDePantalon = largeurBasDePantalon;
	}
	
	@Override
	public String getCategorie() {
		return "PANTALON";
	}


	public Double getTourDeCeinture() {
		return tourDeCeinture;
	}


	public void setTourDeCeinture(Double tourDeCeinture) {
		this.tourDeCeinture = tourDeCeinture;
	}


	public Double getTourDeBassin() {
		return tourDeBassin;
	}


	public void setTourDeBassin(Double tourDeBassin) {
		this.tourDeBassin = tourDeBassin;
	}


	public Double getLongueurExterieur() {
		return longueurExterieur;
	}


	public void setLongueurExterieur(Double longueurExterieur) {
		this.longueurExterieur = longueurExterieur;
	}


	public Double getLongueurEntrejambe() {
		return longueurEntrejambe;
	}


	public void setLongueurEntrejambe(Double longueurEntrejambe) {
		this.longueurEntrejambe = longueurEntrejambe;
	}


	public Double getFourche() {
		return fourche;
	}


	public void setFourche(Double fourche) {
		this.fourche = fourche;
	}


	public Double getTourDeCuisse() {
		return tourDeCuisse;
	}


	public void setTourDeCuisse(Double tourDeCuisse) {
		this.tourDeCuisse = tourDeCuisse;
	}


	public Double getTourDeGenou() {
		return tourDeGenou;
	}


	public void setTourDeGenou(Double tourDeGenou) {
		this.tourDeGenou = tourDeGenou;
	}


	public Double getTourDeMollet() {
		return tourDeMollet;
	}


	public void setTourDeMollet(Double tourDeMollet) {
		this.tourDeMollet = tourDeMollet;
	}


	public Double getLargeurBasDePantalon() {
		return largeurBasDePantalon;
	}


	public void setLargeurBasDePantalon(Double largeurBasDePantalon) {
		this.largeurBasDePantalon = largeurBasDePantalon;
	}


	@Override
	public String toString() {
		return "ReleveMesurePantalon [tourDeCeinture=" + tourDeCeinture + ", tourDeBassin=" + tourDeBassin
				+ ", longueurExterieur=" + longueurExterieur + ", longueurEntrejambe=" + longueurEntrejambe
				+ ", fourche=" + fourche + ", tourDeCuisse=" + tourDeCuisse + ", tourDeGenou=" + tourDeGenou
				+ ", tourDeMollet=" + tourDeMollet + ", largeurBasDePantalon=" + largeurBasDePantalon + "]";
	}
	
	
		
}
