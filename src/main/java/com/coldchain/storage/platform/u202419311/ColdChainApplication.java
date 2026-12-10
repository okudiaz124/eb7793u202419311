package com.coldchain.storage.platform.u202419311;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Starts the ColdChain REST API.
 * @author Matthew Shinko Okuhama Diaz
 */
@SpringBootApplication
@EnableJpaAuditing
@OpenAPIDefinition(info = @Info(title = "ColdChain Storage", version = "v1", description = "Cold room capacity and booking operations"))
public class ColdChainApplication {
    public static void main(String[] args) {
        SpringApplication.run(ColdChainApplication.class, args);
    }
}

// Configura el inicio de ColdChain
