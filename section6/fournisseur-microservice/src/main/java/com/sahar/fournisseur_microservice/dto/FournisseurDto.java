package com.sahar.fournisseur_microservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FournisseurDto {
    private Long id;
    private String nomFour;
    private String adresse;
    private String codeLun;
    private String marque;
}
