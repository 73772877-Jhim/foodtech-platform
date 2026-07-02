package com.foodtech.platform.core.regional.ports.outbound;

import com.foodtech.platform.core.regional.domain.models.TraceabilityStep;
import java.util.List;

public interface TraceabilityQueryPort {
    List<TraceabilityStep> findStepsByLote(String loteId);
}