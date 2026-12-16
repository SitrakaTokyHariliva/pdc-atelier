package mg.atelier.pdc.model;

import java.time.LocalDate;

public abstract class ReleveMesure {
	private Long id;
	private LocalDate dateReleve;
	private String commentaire;
	
	public ReleveMesure() {
		
	}

	public ReleveMesure(Long id, LocalDate dateReleve, String commentaire) {
		super();
		this.id = id;
		this.dateReleve = dateReleve;
		this.commentaire = commentaire;
	}
	
	public abstract String getCategorie();

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public LocalDate getDateReleve() {
		return dateReleve;
	}

	public void setDateReleve(LocalDate dateReleve) {
		this.dateReleve = dateReleve;
	}

	public String getCommentaire() {
		return commentaire;
	}

	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}
	
	
	
	
}
