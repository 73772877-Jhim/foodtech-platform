package com.foodtech.platform.core.regional.application;

import com.foodtech.platform.core.regional.domain.models.TraceabilityStep;
import com.foodtech.platform.core.regional.ports.inbound.GetTraceabilityUseCase;
import com.foodtech.platform.core.regional.ports.outbound.TraceabilityQueryPort;
import java.util.List;

public class GetTraceabilityUseCaseImpl implements GetTraceabilityUseCase {

    private final TraceabilityQueryPort traceabilityQueryPort;

    public GetTraceabilityUseCaseImpl(TraceabilityQueryPort traceabilityQueryPort) {
        this.traceabilityQueryPort = traceabilityQueryPort;
    }

    @Override
    public List<TraceabilityStep> execute(String loteId) {
        return traceabilityQueryPort.findStepsByLote(loteId);
    }
}