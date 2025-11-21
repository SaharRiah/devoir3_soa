package com.sahar.fournisseur_microservice.repos;

import com.sahar.fournisseur_microservice.entities.Fournisseur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FournisseurRepository extends JpaRepository<Fournisseur, Long> {
}
