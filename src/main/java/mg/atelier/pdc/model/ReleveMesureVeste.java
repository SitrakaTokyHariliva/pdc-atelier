package mg.atelier.pdc.model;

public class ReleveMesureVeste extends ReleveMesure {
	private Double tourDePoitrine;
	private Double tourDeTaille;
	private Double largeurEpaule;
	private Double largeurDos;
	private Double longueurDeVeste;
	private Double longueurDevant;
	private Double longueurDeManche;
	private Double tourDeBiceps;
	private Double tourDePoignet;
	private Double profondeurDEmmanchure;
	private Double tourDuCoup;
	
	public ReleveMesureVeste() {
		
	}

	public ReleveMesureVeste(Double tourDePoitrine, Double tourDeTaille, Double largeurEpaule, Double largeurDos,
			Double longueurDeVeste, Double longueurDevant, Double longueurDeManche, Double tourDeBiceps,
			Double tourDePoignet, Double profondeurDEmmanchure, Double tourDuCoup) {
		super();
		this.tourDePoitrine = tourDePoitrine;
		this.tourDeTaille = tourDeTaille;
		this.largeurEpaule = largeurEpaule;
		this.largeurDos = largeurDos;
		this.longueurDeVeste = longueurDeVeste;
		this.longueurDevant = longueurDevant;
		this.longueurDeManche = longueurDeManche;
		this.tourDeBiceps = tourDeBiceps;
		this.tourDePoignet = tourDePoignet;
		this.profondeurDEmmanchure = profondeurDEmmanchure;
		this.tourDuCoup = tourDuCoup;
	}
	
	@Override
	public String getCategorie() {
		return "VESTE";
	}

	public Double getTourDePoitrine() {
		return tourDePoitrine;
	}

	public void setTourDePoitrine(Double tourDePoitrine) {
		this.tourDePoitrine = tourDePoitrine;
	}

	public Double getTourDeTaille() {
		return tourDeTaille;
	}

	public void setTourDeTaille(Double tourDeTaille) {
		this.tourDeTaille = tourDeTaille;
	}

	public Double getLargeurEpaule() {
		return largeurEpaule;
	}

	public void setLargeurEpaule(Double largeurEpaule) {
		this.largeurEpaule = largeurEpaule;
	}

	public Double getLargeurDos() {
		return largeurDos;
	}

	public void setLargeurDos(Double largeurDos) {
		this.largeurDos = largeurDos;
	}

	public Double getLongueurDeVeste() {
		return longueurDeVeste;
	}

	public void setLongueurDeVeste(Double longueurDeVeste) {
		this.longueurDeVeste = longueurDeVeste;
	}

	public Double getLongueurDevant() {
		return longueurDevant;
	}

	public void setLongueurDevant(Double longueurDevant) {
		this.longueurDevant = longueurDevant;
	}

	public Double getLongueurDeManche() {
		return longueurDeManche;
	}

	public void setLongueurDeManche(Double longueurDeManche) {
		this.longueurDeManche = longueurDeManche;
	}

	public Double getTourDeBiceps() {
		return tourDeBiceps;
	}

	public void setTourDeBiceps(Double tourDeBiceps) {
		this.tourDeBiceps = tourDeBiceps;
	}

	public Double getTourDePoignet() {
		return tourDePoignet;
	}

	public void setTourDePoignet(Double tourDePoignet) {
		this.tourDePoignet = tourDePoignet;
	}

	public Double getProfondeurDEmmanchure() {
		return profondeurDEmmanchure;
	}

	public void setProfondeurDEmmanchure(Double profondeurDEmmanchure) {
		this.profondeurDEmmanchure = profondeurDEmmanchure;
	}

	public Double getTourDuCoup() {
		return tourDuCoup;
	}

	public void setTourDuCoup(Double tourDuCoup) {
		this.tourDuCoup = tourDuCoup;
	}

	@Override
	public String toString() {
		return "ReleveMesureVeste [tourDePoitrine=" + tourDePoitrine + ", tourDeTaille=" + tourDeTaille
				+ ", largeurEpaule=" + largeurEpaule + ", largeurDos=" + largeurDos + ", longueurDeVeste="
				+ longueurDeVeste + ", longueurDevant=" + longueurDevant + ", longueurDeManche=" + longueurDeManche
				+ ", tourDeBiceps=" + tourDeBiceps + ", tourDePoignet=" + tourDePoignet + ", profondeurDEmmanchure="
				+ profondeurDEmmanchure + ", tourDuCoup=" + tourDuCoup + "]";
	}
	
	

}
