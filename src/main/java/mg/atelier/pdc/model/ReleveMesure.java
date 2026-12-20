package mg.atelier.pdc.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;


@Entity
@Table(name = "releves_mesure")
@Inheritance(strategy = InheritanceType.JOINED)
@DiscriminatorColumn(name = "type_releve", length = 30)

public abstract class ReleveMesure {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private LocalDate dateReleve;
	
	@Column(length = 255)
	private String commentaire;
	
	public ReleveMesure() {
		
	}

	public ReleveMesure(LocalDate dateReleve, String commentaire) {
		super();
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
