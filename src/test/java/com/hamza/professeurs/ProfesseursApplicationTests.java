package com.hamza.professeurs;

import java.util.Date;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;

import com.hamza.professeurs.entities.Matiere;
import com.hamza.professeurs.entities.Professeur;
import com.hamza.professeurs.repos.ProfesseurRepository;
import com.hamza.professeurs.service.ProfesseurService;

@SpringBootTest
class ProfesseursApplicationTests {

	@Autowired
	private ProfesseurRepository professeurRepository;
	
	@Autowired
	private ProfesseurService professeurService;
	@Test
	public void testCreateProfesseur() {
	Professeur prof = new Professeur("Ahmed",2000.400,new Date());
	professeurRepository.save(prof);
	
	}
	
	@Test
	public void testFindProfesseur()
	{
	Professeur p = professeurRepository.findById(1L).get(); 
	System.out.println(p);
	}
	
	@Test
	public void testUpdateProfesseur()
	{
	Professeur p = professeurRepository.findById(1L).get();
	p.setSalaireProfesseur(1000.0);
	professeurRepository.save(p);
	}
	
	@Test
	public void testDeleteProfesseur()
	{
	professeurRepository.deleteById(1L);;
	}
	
	@Test
	public void testListerTousProfesseur()
	{
	List<Professeur> profs = professeurRepository.findAll();
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	}
	
	@Test
	public void testFindByNomProfesseurContains()
	{
	Page<Professeur> profs = professeurService.getAllProfesseurParPage(0,2);
	System.out.println(profs.getSize());
	System.out.println(profs.getTotalElements());
	System.out.println(profs.getTotalPages());
	profs.getContent().forEach(p -> {System.out.println(p.toString());
	 });
	/*ou bien
	for (Professeur p : profs)
	{
	System.out.println(p);
	} */
	}
	
	@Test
	public void testFindProfesseurByNom()
	{
	List<Professeur> profs = professeurRepository.findByNomProfesseur("Hamza");
	for (Professeur p : profs)
	{
		System.out.println(p);
	}
	}
	
	@Test
	public void testFindProfesseurByNomContains()
	{
	List<Professeur> profs = professeurRepository.findByNomProfesseurContains("H");
	for (Professeur p : profs)
	{
		System.out.println(p);
	}
	}
	
	@Test
	public void testfindByNomSalaire()
	{
	List<Professeur> profs = professeurRepository.findByNomSalaire("Hamza", 1000.0);
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	}
	
	@Test
	public void testfindByMatiere()
	{
	Matiere mat = new Matiere();
	mat.setIdMat(1L);
	List<Professeur> profs = professeurRepository.findByMatiere(mat);
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	}
	
	@Test
	public void testfindByMatiereIdMat()
	{
	List<Professeur> profs = professeurRepository.findByMatiereIdMat(1L);
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	 }
	
	@Test
	public void testfindByOrderByNomProfesseurAsc()
	{
	List<Professeur> profs = professeurRepository.findByOrderByNomProfesseurAsc();
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	}
	
	@Test
	public void testTrierProfesseurNomSalaire()
	{
	List<Professeur> profs = professeurRepository.trierProfesseurNomSalaire();
	for (Professeur p : profs)
	{
	System.out.println(p);
	}
	}
}
