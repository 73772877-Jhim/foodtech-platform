package com.foodtech.platform.infrastructure.adapters;

import com.foodtech.platform.core.aipreventive.ports.outbound.AiPredictionEnginePort;

public class PythonAiEngineAdapter implements AiPredictionEnginePort {

    @Override
    public String getRawPrediction(String cropType) {
        System.out.println("[Python Adapter] Conectando con el script predictivo de Python para: " + cropType);
        return "Python_Model_V2_Output: High Humidity Risk Detected for " + cropType;
    }
}