package com.hamza.professeurs.service;

import java.util.List;

import org.springframework.data.domain.Page;

import com.hamza.professeurs.entities.Matiere;
import com.hamza.professeurs.entities.Professeur;

public interface ProfesseurService {
	Professeur saveProfesseur(Professeur p);
	Professeur updateProfesseur(Professeur p);
	void deleteProfesseur(Professeur p);
	void deleteProfesseurById(Long id);
	Professeur getProfesseur(Long id);
	List<Professeur> getAllProfesseurs();
	
	Page<Professeur> getAllProfesseurParPage(int page, int size);

	List<Professeur> findByNomProfesseur(String nom);
	List<Professeur> findByNomProfesseurContains(String nom);
	List<Professeur> findByNomSalaire (String nom, Double salaire);
	List<Professeur> findByMatiere (Matiere matiere);
	List<Professeur> findByMatiereIdMat(Long id);
	List<Professeur> findByOrderByNomProfesseurAsc();
	List<Professeur> trierProfesseurNomSalaire();
	
	
	List<Matiere> getAllMatieres();
}
