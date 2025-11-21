package com.sahar.lunette_microservice;

import com.sahar.lunette_microservice.entities.Lunette;
import com.sahar.lunette_microservice.repos.LunetteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class LunetteMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LunetteMicroserviceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(LunetteRepository lunetteRepository) {
        return args -> {
            // Exemple de code lunette
            lunetteRepository.save(Lunette.builder()
                    .marque("Ray-Ban")
                    .modele("RB2132")
                    .prix(350.0)
                    .codeLun("LUN-001")
                    .build());

            lunetteRepository.save(Lunette.builder()
                    .marque("Gucci")
                    .modele("GG1001S")
                    .prix(480.0)
                    .codeLun("LUN-002")
                    .build());

            lunetteRepository.save(Lunette.builder()
                    .marque("Prada")
                    .modele("PR12OS")
                    .prix(520.0)
                    .codeLun("LUN-003")
                    .build());
        };
    }
}
