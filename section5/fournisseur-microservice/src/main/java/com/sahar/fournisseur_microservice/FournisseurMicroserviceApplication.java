package com.sahar.fournisseur_microservice;

import com.sahar.fournisseur_microservice.entities.Fournisseur;
import com.sahar.fournisseur_microservice.repos.FournisseurRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;
@EnableFeignClients
@SpringBootApplication
public class FournisseurMicroserviceApplication {

    public static void main(String[] args) {
        SpringApplication.run(FournisseurMicroserviceApplication.class, args);
    }

    // Ajouter un fournisseur au démarrage
    @Bean
    CommandLineRunner commandLineRunner(FournisseurRepository fournisseurRepository) {
        return args -> {
            fournisseurRepository.save(Fournisseur.builder()
                    .nomFour("OpticVision")
                    .adresse("Tunis, Avenue Habib Bourguiba")
                    .codeLun("LUN-001")
                    .build());
        };
    }
    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}
