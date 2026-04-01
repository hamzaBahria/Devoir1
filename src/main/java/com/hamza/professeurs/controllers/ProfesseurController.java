package com.hamza.professeurs.controllers;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.hamza.professeurs.entities.Matiere;
import com.hamza.professeurs.entities.Professeur;
import com.hamza.professeurs.service.ProfesseurService;

import jakarta.validation.Valid;

@Controller
public class ProfesseurController {
	@Autowired
	ProfesseurService professeurService;

	@RequestMapping("/ListeProfesseurs")
	public String ListeProfesseurs(ModelMap modelMap,
			@RequestParam (name="page",defaultValue = "0") int page,
			@RequestParam (name="size", defaultValue = "3") int size) 
	{
		Page<Professeur> profs = professeurService.getAllProfesseurParPage(page, size);
		modelMap.addAttribute("professeurs", profs);
		 modelMap.addAttribute("pages", new int[profs.getTotalPages()]);
		modelMap.addAttribute("currentPage", page);
		modelMap.addAttribute("size", size);
		return "ListeProfesseurs";
	}

	@RequestMapping("/showCreate")
	public String showCreate(ModelMap modelMap) {
		List<Matiere> mats = professeurService.getAllMatieres();
		modelMap.addAttribute("professeur", new Professeur());
		modelMap.addAttribute("mode", "new");
		modelMap.addAttribute("matieres", mats);
		return "formProfesseur";
	}

	@RequestMapping("/saveProfesseur")
	public String saveProfesseur(@Valid Professeur professeur, BindingResult bindingResult,
			@RequestParam (name="page",defaultValue = "0") int page,
			  @RequestParam (name="size", defaultValue = "2") int size) 
	{
		int currentPage;
		boolean isNew = false;
		if (bindingResult.hasErrors()) return "formProfesseur";
		
		if (professeur.getIdProfesseur()==null) // ajout
			isNew = true;
			
		professeurService.saveProfesseur(professeur);
		
		if (isNew) //ajout
		{
		Page<Professeur> profs = professeurService.getAllProfesseurParPage(page, size);
		currentPage = profs.getTotalPages()-1;
		}
		else //modif
		currentPage=page;
		
		return ("redirect:/ListeProfesseurs?page="+currentPage+"&size="+size);
	}

	@RequestMapping("/supprimerProfesseur")
	public String supprimerProfesseur(@RequestParam("id") Long id, ModelMap modelMap,
									  @RequestParam (name="page",defaultValue = "0") int page,
									  @RequestParam (name="size", defaultValue = "2") int size) 
	{
		professeurService.deleteProfesseurById(id);
		Page<Professeur> profs = professeurService.getAllProfesseurParPage(page, 
				size);
				modelMap.addAttribute("professeurs", profs);
				modelMap.addAttribute("pages", new int[profs.getTotalPages()]);
				modelMap.addAttribute("currentPage", page);
				modelMap.addAttribute("size", size);
		return "ListeProfesseurs";
	}

	@RequestMapping("/modifierProfesseur")
	public String editerProfesseur(@RequestParam("id") Long id, ModelMap modelMap,
			@RequestParam (name="page",defaultValue = "0") int page,
			  @RequestParam (name="size", defaultValue = "2") int size)  {
		Professeur p = professeurService.getProfesseur(id);
		List<Matiere> mats = professeurService.getAllMatieres();
		modelMap.addAttribute("professeur", p);
		modelMap.addAttribute("mode", "edit");
		modelMap.addAttribute("matieres", mats);
		modelMap.addAttribute("page", page);
		modelMap.addAttribute("size", size);
		return "formProfesseur";
	}

	@RequestMapping("/updateProfesseur")
	public String updateProfesseur(@ModelAttribute("produit") Professeur professeur, @RequestParam("date") String date,
			ModelMap modelMap) throws ParseException {
//conversion de la date 
		SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
		Date dateCreation = dateformat.parse(String.valueOf(date));
		professeur.setDateCreation(dateCreation);

		professeurService.updateProfesseur(professeur);
		List<Professeur> profs = professeurService.getAllProfesseurs();
		modelMap.addAttribute("produits", profs);
		return "listeProfesseur";
	}
}