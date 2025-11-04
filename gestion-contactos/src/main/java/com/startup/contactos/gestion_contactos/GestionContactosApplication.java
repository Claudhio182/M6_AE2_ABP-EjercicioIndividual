package com.startup.contactos.gestion_contactos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 1. Importar estas dos clases
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
// 2. Extender la clase
public class GestionContactosApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(GestionContactosApplication.class, args);
    }

    // 3. Añadir este método
    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        return builder.sources(GestionContactosApplication.class);
    }
}