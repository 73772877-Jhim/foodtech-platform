package com.foodtech.platform.core.production.ports.inbound;

import com.foodtech.platform.core.production.domain.models.Harvest;
import java.util.List;

public interface RegisterHarvestUseCase {
    void register(Harvest harvest);
    List<Harvest> getHistory();
}