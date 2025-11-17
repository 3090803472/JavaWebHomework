package com.electronic.domain.repository;

import com.electronic.domain.model.Inventory;
import java.util.List;

/**
 * 库存仓储接口
 */
public interface InventoryRepository {
    Integer getCurrentStock(Long componentTypeId);
    List<Inventory> getAllInventory();
    List<Inventory> getInventoryHistory(Long componentTypeId);
}

