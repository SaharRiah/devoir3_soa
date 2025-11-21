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

    @GetMapping("{codeLun}")
    public ResponseEntity<LunetteDto> getLunetteByCodeLun(@PathVariable("codeLun") String codeLun) {
        return new ResponseEntity<>(
                lunetteService.getLunetteByCodeLun(codeLun),
                HttpStatus.OK
        );
    }
}
