package com.sahar.lunette_microservice.restControllers;

import com.sahar.lunette_microservice.dto.LunetteDto;
import com.sahar.lunette_microservice.service.LunetteService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lunettes")
@AllArgsConstructor
public class LunetteController {
    private LunetteService lunetteService;

    @GetMapping("{modele}")
    public ResponseEntity<LunetteDto> getLunetteByModele(@PathVariable("modele") String modele) {
        return new ResponseEntity<>(
                lunetteService.getLunetteByModele(modele),
                HttpStatus.OK
        );
    }
}
