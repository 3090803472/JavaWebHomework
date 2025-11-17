package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.Inventory;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface InventoryMapper {
    Integer getCurrentStock(@Param("componentTypeId") Long componentTypeId);
    List<Inventory> getAllInventory();
    List<Inventory> getInventoryHistory(@Param("componentTypeId") Long componentTypeId);
}

