package com.example.contabilidadbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ContabilidadBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(ContabilidadBackendApplication.class, args);
        System.out.println("✅ Sistema Contable (PCGE) iniciado en http://localhost:8080");
    }

}
