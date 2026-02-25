package com.hamza.professeurs.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hamza.professeurs.entities.Professeur;

public interface ProfesseurRepository extends JpaRepository<Professeur, Long> {

}
