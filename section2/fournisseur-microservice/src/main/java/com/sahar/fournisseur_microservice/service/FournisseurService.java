package com.sahar.fournisseur_microservice.service;

import com.sahar.fournisseur_microservice.dto.FournisseurDto;

public interface FournisseurService {
    FournisseurDto getFournisseurById(Long id);
}
