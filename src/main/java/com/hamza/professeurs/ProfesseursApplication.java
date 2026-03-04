package com.hamza.professeurs;

import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.hamza.professeurs.entities.Professeur;
import com.hamza.professeurs.service.ProfesseurService;

@SpringBootApplication
public class ProfesseursApplication /*implements CommandLineRunner*/ {
	
	@Autowired
	ProfesseurService  professeurService;

	public static void main(String[] args) {
		SpringApplication.run(ProfesseursApplication.class, args);
	}

	/*@Override
	public void run(String... args) throws Exception {
		professeurService.saveProfesseur(new Professeur("Hamza", 2500.500, new Date()));
		professeurService.saveProfesseur(new Professeur("ALi", 3000.500, new Date()));
		professeurService.saveProfesseur(new Professeur("Mohamed", 1500.500, new Date()));
	}*/

}
