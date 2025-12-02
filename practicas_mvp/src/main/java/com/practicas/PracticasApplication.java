package com.practicas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.awt.GraphicsEnvironment;

@SpringBootApplication
public class PracticasApplication {

    public static void main(String[] args) {
        SpringApplication.run(PracticasApplication.class, args);

        // Solo abre el navegador si NO estamos en modo headless (DevTools restart)
        if (!GraphicsEnvironment.isHeadless()) {
            try {
                java.awt.Desktop.getDesktop().browse(java.net.URI.create("http://localhost:8080/static/html/login.html"));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}