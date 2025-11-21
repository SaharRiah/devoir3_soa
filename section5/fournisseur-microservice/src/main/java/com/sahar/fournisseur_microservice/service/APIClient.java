package com.sahar.fournisseur_microservice.service;


import com.sahar.fournisseur_microservice.dto.LunetteDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//@FeignClient(url = "http://localhost:8090", value = "LUNETTE-MICROSERVICE")
@FeignClient(name = "LUNETTE-MICROSERVICE")
public interface APIClient {
    @GetMapping("api/lunettes/{lunette-code}")
    LunetteDto getLunetteByCodeLun(@PathVariable("lunette-code")String lunetteCode);
}
