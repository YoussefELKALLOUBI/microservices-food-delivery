package com.example.gestionlivraison;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
public class GestionLivraisonApplication {

    public static void main(String[] args) {
        SpringApplication.run(GestionLivraisonApplication.class, args);
    }

}
