package com.foodtech.platform.core.aipreventive.application;

import com.foodtech.platform.core.aipreventive.domain.models.AiRecommendation;
import com.foodtech.platform.core.aipreventive.ports.inbound.GetAiRecommendationsUseCase;
import com.foodtech.platform.core.aipreventive.ports.outbound.AiPredictionEnginePort;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class GetAiRecommendationsUseCaseImpl implements GetAiRecommendationsUseCase {
    
    private final AiPredictionEnginePort predictionEnginePort;

    public GetAiRecommendationsUseCaseImpl(AiPredictionEnginePort predictionEnginePort) {
        this.predictionEnginePort = predictionEnginePort;
    }

    @Override
    public List<AiRecommendation> execute(String cropType) {
        String rawData = predictionEnginePort.getRawPrediction(cropType);
        List<AiRecommendation> recommendations = new ArrayList<>();
        
        String recommendationText = "Basado en el reporte [" + rawData + "]: Se recomienda ajustar el riego en un 15% para prevenir plagas.";
        double confidence = 0.92;
        
        recommendations.add(new AiRecommendation(
            UUID.randomUUID().toString(),
            cropType,
            recommendationText,
            confidence
        ));
        
        return recommendations;
    }
}