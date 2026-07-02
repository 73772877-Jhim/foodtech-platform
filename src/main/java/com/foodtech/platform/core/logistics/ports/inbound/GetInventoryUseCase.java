package com.foodtech.platform.core.logistics.ports.inbound;

import com.foodtech.platform.core.logistics.domain.models.InventoryItem;
import java.util.List;

public interface GetInventoryUseCase {
    List<InventoryItem> execute();
}