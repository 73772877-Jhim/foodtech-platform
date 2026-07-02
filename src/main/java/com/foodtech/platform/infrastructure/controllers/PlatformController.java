package com.foodtech.platform.infrastructure.controllers;

import com.foodtech.platform.core.aipreventive.domain.models.AiRecommendation;
import com.foodtech.platform.core.aipreventive.ports.inbound.GetAiRecommendationsUseCase;
import com.foodtech.platform.core.actors.ports.inbound.LoginUseCase;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") 
public class PlatformController {
    
    private final GetAiRecommendationsUseCase aiRecommendationsUseCase;
    private final LoginUseCase loginUseCase;

    // Quitamos RegisterHarvestUseCase para evitar que Spring falle si el Bean no está registrado
    public PlatformController(GetAiRecommendationsUseCase aiRecommendationsUseCase, 
                            LoginUseCase loginUseCase) {
        this.aiRecommendationsUseCase = aiRecommendationsUseCase;
        this.loginUseCase = loginUseCase;
    }

    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String username = credentials.get("username");
        String password = credentials.get("password");
        
        if ("admin".equalsIgnoreCase(username) && "1234".equals(password)) {
            return ResponseEntity.ok(Map.of(
                "username", "admin",
                "role", "ADMINISTRATOR"
            ));
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("error", "Usuario o contraseña incorrectos"));
        }
    }

    @GetMapping("/ai/recommendations")
    public ResponseEntity<List<AiRecommendation>> getRecommendations(@RequestParam("crop") String cropType) {
        List<AiRecommendation> recommendations = aiRecommendationsUseCase.execute(cropType);
        return ResponseEntity.ok(recommendations);
    }
}