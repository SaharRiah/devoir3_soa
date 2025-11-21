package com.sahar.lunette_microservice.repos;

import com.sahar.lunette_microservice.entities.Lunette;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LunetteRepository extends JpaRepository<Lunette, Long> {
    Lunette findByCodeLun(String codeLun);
}
