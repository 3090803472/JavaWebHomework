package com.electronic.domain.model;

import lombok.Data;
import java.time.LocalDate;

/**
 * 入库记录实体
 */
@Data
public class StockInRecord {
    private Long id;
    private Long componentTypeId;
    private Integer quantity;
    private LocalDate purchaseDate;
    private String purchaser;
    private ComponentType componentType; // 关联元器件类型
}

