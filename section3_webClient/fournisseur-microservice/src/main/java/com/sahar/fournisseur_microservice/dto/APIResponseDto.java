package com.sahar.fournisseur_microservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponseDto {
    private FournisseurDto fournisseurDto;
    private LunetteDto lunetteDto;
}
