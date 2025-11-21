package com.sahar.fournisseur_microservice.restControllers;

import com.sahar.fournisseur_microservice.dto.APIResponseDto;
import com.sahar.fournisseur_microservice.dto.FournisseurDto;
import com.sahar.fournisseur_microservice.service.FournisseurService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/fournisseurs")
@AllArgsConstructor
public class FournisseurController {

    private FournisseurService fournisseurService;

    @GetMapping("{id}")
    public ResponseEntity<APIResponseDto> getFournisseurById(@PathVariable("id") Long id) {
        return new ResponseEntity<APIResponseDto>(fournisseurService.getFournisseurById(id), HttpStatus.OK);
    }
}
