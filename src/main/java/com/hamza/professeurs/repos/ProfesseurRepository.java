package com.hamza.professeurs.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.hamza.professeurs.entities.Matiere;
import com.hamza.professeurs.entities.Professeur;

public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {
	
	List<Professeur> findByNomProfesseur(String nom);
	List<Professeur> findByNomProfesseurContains(String nom);
	
	/*@Query("select p from Professeur p where p.nomProfesseur like %?1 and p.salaireProfesseur > ?2")
	List<Professeur> findByNomSalaire (String nom, Double salaire);*/
	
	@Query("select p from Professeur p where p.nomProfesseur like %:nom and p.salaireProfesseur > :salaire")
	List<Professeur> findByNomSalaire (@Param("nom") String nom,@Param("salaire") Double salaire);

	@Query("select p from Professeur p where p.matiere = ?1")
	List<Professeur> findByMatiere (Matiere matiere);
	
	List<Professeur> findByMatiereIdMat(Long id);
	
	List<Professeur> findByOrderByNomProfesseurAsc();
	
	@Query("select p from Professeur p order by p.nomProfesseur ASC, p.salaireProfesseur DESC")
	List<Professeur> trierProfesseurNomSalaire ();
	
}
