package com.foodtech.platform.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.foodtech.platform.core.aipreventive.application.GetAiRecommendationsUseCaseImpl;
import com.foodtech.platform.core.aipreventive.ports.inbound.GetAiRecommendationsUseCase;
import com.foodtech.platform.core.aipreventive.ports.outbound.AiPredictionEnginePort;
import com.foodtech.platform.infrastructure.adapters.PythonAiEngineAdapter;
import com.foodtech.platform.infrastructure.adapters.InMemoryDatabaseAdapter;

import com.foodtech.platform.core.actors.application.LoginUseCaseImpl;
import com.foodtech.platform.core.actors.ports.inbound.LoginUseCase;

@Configuration
public class HexagonBeansConfig {
    
    @Bean
    public AiPredictionEnginePort aiPredictionEnginePort() {
        return new PythonAiEngineAdapter();
    }

    @Bean
    public InMemoryDatabaseAdapter userDatabaseAdapter() {
        return new InMemoryDatabaseAdapter();
    }

    @Bean
    public GetAiRecommendationsUseCase getAiRecommendationsUseCase(AiPredictionEnginePort aiPort) {
        return new GetAiRecommendationsUseCaseImpl(aiPort);
    }

    @Bean
    public LoginUseCase loginUseCase(InMemoryDatabaseAdapter dbAdapter) {
        return new LoginUseCaseImpl(dbAdapter);
    }
    
    // 💡 Quitamos el @Bean que instanciaba al viejo PlatformController aquí. 
    // Ahora Spring Boot se encarga por completo de gestionar el ciclo de vida del controlador REST de forma automática.
}