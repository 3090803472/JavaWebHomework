package com.electronic.domain.model;

import lombok.Data;
import java.time.LocalDate;

/**
 * 取用记录实体
 */
@Data
public class StockOutRecord {
    private Long id;
    private Long componentTypeId;
    private Integer quantity;
    private LocalDate takeDate;
    private String taker;
    private ComponentType componentType; // 关联元器件类型
}

