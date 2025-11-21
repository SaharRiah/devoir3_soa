package com.sahar.lunette_microservice.restControllers;

import com.sahar.lunette_microservice.config.Configuration;
import com.sahar.lunette_microservice.dto.LunetteDto;
import com.sahar.lunette_microservice.service.LunetteService;
import lombok.AllArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/lunettes")
//@AllArgsConstructor
public class LunetteController {
    private LunetteService lunetteService;




    @Value("${build.version}")
    private String buildVersion;



    @Autowired
    Configuration configuration;

    public  LunetteController(LunetteService lunetteService){
        this.lunetteService=lunetteService;
    }



    @GetMapping("{codeLun}")
    public ResponseEntity<LunetteDto> getLunetteByCodeLun(@PathVariable("codeLun") String codeLun) {
        return new ResponseEntity<>(
                lunetteService.getLunetteByCodeLun(codeLun),
                HttpStatus.OK
        );
    }

    @GetMapping("/version")
    public ResponseEntity<String> version()
    {
        return
                ResponseEntity.status(HttpStatus.OK).body(buildVersion);
    }



    @GetMapping("/author")
    public  ResponseEntity<String> retrieveAuthorInfo() {
        return
                ResponseEntity.status(HttpStatus.OK)
                        .body(configuration.getName()+" "+configuration.getEmail() );
    }

}
