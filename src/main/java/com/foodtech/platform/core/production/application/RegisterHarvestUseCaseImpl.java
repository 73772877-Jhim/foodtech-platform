package com.foodtech.platform.core.production.application;

import com.foodtech.platform.core.production.domain.models.Harvest;
import com.foodtech.platform.core.production.ports.inbound.RegisterHarvestUseCase;
import com.foodtech.platform.core.production.ports.outbound.HarvestRepositoryPort;
import java.util.List;

public class RegisterHarvestUseCaseImpl implements RegisterHarvestUseCase {
    
    private final HarvestRepositoryPort harvestRepositoryPort;

    public RegisterHarvestUseCaseImpl(HarvestRepositoryPort harvestRepositoryPort) {
        this.harvestRepositoryPort = harvestRepositoryPort;
    }

    @Override
    public void register(Harvest harvest) {
        if (harvest.getCantidadKg() <= 0) {
            throw new IllegalArgumentException("La cantidad de cosecha ingresada debe ser estrictamente mayor a 0 kg.");
        }
        harvestRepositoryPort.save(harvest);
    }

    @Override
    public List<Harvest> getHistory() {
        return harvestRepositoryPort.findAll();
    }
}