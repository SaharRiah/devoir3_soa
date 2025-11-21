package com.sahar.lunette_microservice.service;

import com.sahar.lunette_microservice.dto.LunetteDto;
import com.sahar.lunette_microservice.entities.Lunette;
import com.sahar.lunette_microservice.repos.LunetteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LunetteServiceImpl implements LunetteService {
    @Autowired
    LunetteRepository lunetteRepository;

    @Override
    public LunetteDto getLunetteByCodeLun(String codeLun) {
        Lunette lun = lunetteRepository.findByCodeLun(codeLun);
        return new LunetteDto(
                lun.getId(),
                lun.getMarque(),
                lun.getModele(),
                lun.getPrix(),
                lun.getCodeLun()

        );
    }
}
