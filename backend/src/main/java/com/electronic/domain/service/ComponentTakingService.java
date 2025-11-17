package com.electronic.domain.service;

import com.electronic.domain.model.ComponentType;
import com.electronic.domain.model.StockOutRecord;
import com.electronic.domain.repository.ComponentTypeRepository;
import com.electronic.domain.repository.InventoryRepository;
import org.springframework.stereotype.Service;

/**
 * 元器件取用领域服务
 */
@Service
public class ComponentTakingService {
    
    private final ComponentTypeRepository componentTypeRepository;
    private final InventoryRepository inventoryRepository;

    public ComponentTakingService(ComponentTypeRepository componentTypeRepository,
                                  InventoryRepository inventoryRepository) {
        this.componentTypeRepository = componentTypeRepository;
        this.inventoryRepository = inventoryRepository;
    }

    /**
     * 执行取用操作
     * @param componentTypeId 元器件类型ID
     * @param quantity 取用数量
     * @param taker 取用人
     * @return 取用记录
     * @throws IllegalArgumentException 如果库存不足或元器件类型不存在
     */
    public StockOutRecord takeComponent(Long componentTypeId, Integer quantity, String taker) {
        // 检查元器件类型是否存在
        ComponentType componentType = componentTypeRepository.findById(componentTypeId);
        if (componentType == null) {
            throw new IllegalArgumentException("元器件类型不存在");
        }

        // 检查库存是否充足
        Integer currentStock = inventoryRepository.getCurrentStock(componentTypeId);
        if (currentStock == null || currentStock < quantity) {
            throw new IllegalArgumentException("库存不足，当前库存：" + (currentStock == null ? 0 : currentStock));
        }

        // 创建取用记录
        StockOutRecord record = new StockOutRecord();
        record.setComponentTypeId(componentTypeId);
        record.setQuantity(quantity);
        record.setTakeDate(java.time.LocalDate.now());
        record.setTaker(taker);

        return record;
    }
}

