package com.sahar.fournisseur_microservice.service;

import com.sahar.fournisseur_microservice.dto.APIResponseDto;
import com.sahar.fournisseur_microservice.dto.FournisseurDto;

public interface FournisseurService {
    APIResponseDto getFournisseurById(Long id);
}
