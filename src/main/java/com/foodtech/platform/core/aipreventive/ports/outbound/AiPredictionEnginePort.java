package com.foodtech.platform.core.aipreventive.ports.outbound;

public interface AiPredictionEnginePort {
    String getRawPrediction(String cropType);
}