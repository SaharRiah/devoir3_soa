package com.sahar.lunette_microservice.service;

import com.sahar.lunette_microservice.dto.LunetteDto;

public interface LunetteService {
    LunetteDto getLunetteByModele(String modele);
}
