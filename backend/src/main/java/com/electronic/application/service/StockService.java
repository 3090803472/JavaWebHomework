package com.electronic.application.service;

import com.electronic.domain.model.Inventory;
import com.electronic.domain.model.StockInRecord;
import com.electronic.domain.model.StockOutRecord;
import com.electronic.domain.repository.InventoryRepository;
import com.electronic.domain.repository.StockInRecordRepository;
import com.electronic.domain.repository.StockOutRecordRepository;
import com.electronic.domain.service.ComponentTakingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class StockService {
    private final StockInRecordRepository stockInRecordRepository;
    private final StockOutRecordRepository stockOutRecordRepository;
    private final InventoryRepository inventoryRepository;
    private final ComponentTakingService componentTakingService;

    public StockService(StockInRecordRepository stockInRecordRepository,
                       StockOutRecordRepository stockOutRecordRepository,
                       InventoryRepository inventoryRepository,
                       ComponentTakingService componentTakingService) {
        this.stockInRecordRepository = stockInRecordRepository;
        this.stockOutRecordRepository = stockOutRecordRepository;
        this.inventoryRepository = inventoryRepository;
        this.componentTakingService = componentTakingService;
    }

    @Transactional
    public void stockIn(StockInRecord record) {
        stockInRecordRepository.save(record);
    }

    @Transactional
    public void stockOut(StockOutRecord record) {
        // 使用领域服务执行取用逻辑
        StockOutRecord validatedRecord = componentTakingService.takeComponent(
            record.getComponentTypeId(),
            record.getQuantity(),
            record.getTaker()
        );
        stockOutRecordRepository.save(validatedRecord);
    }

    public List<Inventory> getAllInventory() {
        return inventoryRepository.getAllInventory();
    }

    public List<Inventory> getInventoryHistory(Long componentTypeId) {
        return inventoryRepository.getInventoryHistory(componentTypeId);
    }
}

