package com.foodtech.platform.core.logistics.application;

import com.foodtech.platform.core.logistics.domain.models.InventoryItem;
import com.foodtech.platform.core.logistics.ports.inbound.GetInventoryUseCase;
import com.foodtech.platform.core.logistics.ports.outbound.InventoryRepositoryPort;
import java.util.List;

public class GetInventoryUseCaseImpl implements GetInventoryUseCase {

    private final InventoryRepositoryPort inventoryRepositoryPort;

    public GetInventoryUseCaseImpl(InventoryRepositoryPort inventoryRepositoryPort) {
        this.inventoryRepositoryPort = inventoryRepositoryPort;
    }

    @Override
    public List<InventoryItem> execute() {
        return inventoryRepositoryPort.findAllStocks();
    }
}