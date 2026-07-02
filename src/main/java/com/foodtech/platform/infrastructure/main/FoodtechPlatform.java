package com.foodtech.platform.infrastructure.main;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
// Le decimos a Spring que busque los Beans y el RestController en la capa de infraestructura
@ComponentScan(basePackages = "com.foodtech.platform.infrastructure")
public class FoodtechPlatform {

    public static void main(String[] args) {
        System.out.println("=== 🚀 INICIANDO SERVIDOR WEB SPRING BOOT FOODTECH ===");
        // Este comando arranca Tomcat en segundo plano y mantiene la app encendida indefinidamente
        SpringApplication.run(FoodtechPlatform.class, args);
    }
}