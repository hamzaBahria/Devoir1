package com.hamza.professeurs.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hamza.professeurs.entities.Matiere;

public interface MatiereRepository extends JpaRepository<Matiere, Long> {

}
