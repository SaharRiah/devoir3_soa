package com.sahar.fournisseur_microservice.service;

import com.sahar.fournisseur_microservice.dto.FournisseurDto;
import com.sahar.fournisseur_microservice.entities.Fournisseur;
import com.sahar.fournisseur_microservice.repos.FournisseurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class FournisseurServiceImpl implements FournisseurService {

    private FournisseurRepository fournisseurRepository;

    @Override
    public FournisseurDto getFournisseurById(Long id) {
        Fournisseur f = fournisseurRepository.findById(id).get();
        return new FournisseurDto(
                f.getId(),
                f.getNomFour(),
                f.getAdresse()
        );
    }
}
