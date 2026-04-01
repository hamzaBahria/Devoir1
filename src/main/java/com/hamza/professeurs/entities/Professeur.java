package com.hamza.professeurs.entities;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

@Entity
public class Professeur {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idProfesseur;
	
	@NotNull
	@Size (min = 4,max = 15)
	private String nomProfesseur;
	
	@Min(value = 1000)
	@Max(value = 10000)
	private Double salaireProfesseur;
	
	
	@Temporal(TemporalType.DATE)
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	@PastOrPresent
	private Date dateCreation;
	
	@ManyToOne
	private Matiere matiere;
	
	public Professeur() {
		super();
	}
	
	public Professeur(String nomProfesseur, Double salaireProfesseur, Date dateCreation) {
		super();
		this.nomProfesseur = nomProfesseur;
		this.salaireProfesseur = salaireProfesseur;
		this.dateCreation = dateCreation;
	}

	public Long getIdProfesseur() {
		return idProfesseur;
	}
	public void setIdProfesseur(Long idProfesseur) {
		this.idProfesseur = idProfesseur;
	}
	public String getNomProfesseur() {
		return nomProfesseur;
	}
	public void setNomProfesseur(String nomProfesseur) {
		this.nomProfesseur = nomProfesseur;
	}
	public Double getSalaireProfesseur() {
		return salaireProfesseur;
	}
	public void setSalaireProfesseur(Double salaireProfesseur) {
		this.salaireProfesseur = salaireProfesseur;
	}
	public Date getDateCreation() {
		return dateCreation;
	}
	public void setDateCreation(Date dateCreation) {
		this.dateCreation = dateCreation;
	}

	@Override
	public String toString() {
		return "Professeur [idProfesseur=" + idProfesseur + ", nomProfesseur=" + nomProfesseur + ", salaireProfesseur="
				+ salaireProfesseur + ", dateCreation=" + dateCreation + "]";
	}

	public Matiere getMatiere() {
		return matiere;
	}

	public void setMatiere(Matiere matiere) {
		this.matiere = matiere;
	}
	
	
}
