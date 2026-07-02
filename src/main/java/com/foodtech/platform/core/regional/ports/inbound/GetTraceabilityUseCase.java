package com.foodtech.platform.core.regional.ports.inbound;

import com.foodtech.platform.core.regional.domain.models.TraceabilityStep;
import java.util.List;

public interface GetTraceabilityUseCase {
    List<TraceabilityStep> execute(String loteId);
}