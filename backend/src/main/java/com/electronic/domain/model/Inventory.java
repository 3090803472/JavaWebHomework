package com.electronic.domain.model;

import lombok.Data;

/**
 * 库存值对象（衍生概念）
 */
@Data
public class Inventory {
    private Long componentTypeId;
    private String componentName;
    private String componentModel;
    private Integer currentStock; // 当前库存 = 总入库 - 总取用
    private Integer totalIn; // 总入库数量
    private Integer totalOut; // 总取用数量
}

