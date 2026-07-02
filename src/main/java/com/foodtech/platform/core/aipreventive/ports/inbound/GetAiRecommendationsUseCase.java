package com.foodtech.platform.core.aipreventive.ports.inbound;

import com.foodtech.platform.core.aipreventive.domain.models.AiRecommendation;
import java.util.List;

public interface GetAiRecommendationsUseCase {
    List<AiRecommendation> execute(String cropType);
}