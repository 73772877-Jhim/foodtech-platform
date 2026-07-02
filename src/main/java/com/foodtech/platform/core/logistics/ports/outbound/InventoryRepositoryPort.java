package com.foodtech.platform.core.logistics.ports.outbound;

import com.foodtech.platform.core.logistics.domain.models.InventoryItem;
import java.util.List;

public interface InventoryRepositoryPort {
    List<InventoryItem> findAllStocks();
}