package com.foodtech.platform.core.production.ports.outbound;

import com.foodtech.platform.core.production.domain.models.Harvest;
import java.util.List;

public interface HarvestRepositoryPort {
    void save(Harvest harvest);
    List<Harvest> findAll();
}