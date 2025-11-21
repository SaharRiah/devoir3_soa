package com.sahar.fournisseur_microservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LunetteDto {
    private Long id;
    private String marque;
    private String modele;
    private Double prix;
    private String codeLun;
}
