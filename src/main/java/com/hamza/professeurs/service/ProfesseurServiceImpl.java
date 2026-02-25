package com.hamza.professeurs.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.hamza.professeurs.entities.Professeur;
import com.hamza.professeurs.repos.ProfesseurRepository;

@Service
public class ProfesseurServiceImpl implements ProfesseurService{
	
	@Autowired
	ProfesseurRepository professeurRepository;
	
	@Override
	public Professeur saveProfesseur(Professeur p) {
		return professeurRepository.save(p);
	}

	@Override
	public Professeur updateProfesseur(Professeur p) {
		return professeurRepository.save(p);
	}

	@Override
	public void deleteProfesseur(Professeur p) {
		professeurRepository.delete(p);
		
	}

	@Override
	public void deleteProfesseurById(Long id) {
		professeurRepository.deleteById(id);
		
	}

	@Override
	public Professeur getProfesseur(Long id) {
		return professeurRepository.findById(id).get();
	}

	@Override
	public List<Professeur> getAllProfesseurs() {
		return professeurRepository.findAll();
	}

	@Override
	public Page<Professeur> getAllProfesseurParPage(int page, int size) {
		return professeurRepository.findAll(PageRequest.of(page, size));
	}

}
