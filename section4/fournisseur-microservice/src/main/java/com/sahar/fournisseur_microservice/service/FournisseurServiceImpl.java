package com.sahar.fournisseur_microservice.service;

import com.sahar.fournisseur_microservice.dto.APIResponseDto;
import com.sahar.fournisseur_microservice.dto.FournisseurDto;
import com.sahar.fournisseur_microservice.dto.LunetteDto;
import com.sahar.fournisseur_microservice.entities.Fournisseur;
import com.sahar.fournisseur_microservice.repos.FournisseurRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@AllArgsConstructor
@Service
public class FournisseurServiceImpl implements FournisseurService {

    private FournisseurRepository fournisseurRepository;
    //private WebClient webClient;
    private APIClient apiClient;

    @Override
    public APIResponseDto getFournisseurById(Long id) {
        Fournisseur f = fournisseurRepository.findById(id).get();

        /*LunetteDto lunetteDto = webClient.get()
                .uri("http://localhost:8080/api/lunettes/" +f.getCodeLun())
                .retrieve()
                .bodyToMono(LunetteDto.class)
                .block();*/


        LunetteDto lunetteDto = apiClient.getLunetteByCodeLun(f.getCodeLun());



        FournisseurDto fournisseurDto= new FournisseurDto(
                f.getId(),
                f.getNomFour(),
                f.getAdresse(),
                f.getCodeLun(),
                lunetteDto.getMarque()
        );
        APIResponseDto apiResponseDto = new APIResponseDto();
        apiResponseDto.setFournisseurDto(fournisseurDto);
        apiResponseDto.setLunetteDto(lunetteDto);

        return apiResponseDto;
    }
}
