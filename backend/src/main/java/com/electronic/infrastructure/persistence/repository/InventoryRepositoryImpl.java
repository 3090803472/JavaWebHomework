package com.electronic.infrastructure.persistence.repository;

import com.electronic.domain.model.Inventory;
import com.electronic.domain.repository.InventoryRepository;
import com.electronic.infrastructure.persistence.mapper.InventoryMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class InventoryRepositoryImpl implements InventoryRepository {
    private final InventoryMapper inventoryMapper;

    public InventoryRepositoryImpl(InventoryMapper inventoryMapper) {
        this.inventoryMapper = inventoryMapper;
    }

    @Override
    public Integer getCurrentStock(Long componentTypeId) {
        return inventoryMapper.getCurrentStock(componentTypeId);
    }

    @Override
    public List<Inventory> getAllInventory() {
        return inventoryMapper.getAllInventory();
    }

    @Override
    public List<Inventory> getInventoryHistory(Long componentTypeId) {
        return inventoryMapper.getInventoryHistory(componentTypeId);
    }
}

