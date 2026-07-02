package com.foodtech.platform.core.aipreventive.domain.models;

import java.time.LocalDateTime;

public class AiRecommendation {
    // Agregamos 'final' para que los atributos sean inmutables (Sugerencia de NetBeans)
    private final String id;
    private final String cropType;
    private final String recommendationText;
    private final double confidenceScore;
    private final LocalDateTime generatedAt;

    // El constructor se mantiene exactamente igual
    public AiRecommendation(String id, String cropType, String recommendationText, double confidenceScore) {
        this.id = id;
        this.cropType = cropType;
        this.recommendationText = recommendationText;
        this.confidenceScore = confidenceScore;
        this.generatedAt = LocalDateTime.now();
    }

    // Asegúrate de tener también estos métodos Getters debajo de tu constructor:
    public String getId() { return id; }
    public String getCropType() { return cropType; }
    public String getRecommendationText() { return recommendationText; }
    public double getConfidenceScore() { return confidenceScore; }
    public LocalDateTime getGeneratedAt() { return generatedAt; }
}