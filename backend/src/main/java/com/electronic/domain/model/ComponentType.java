package com.electronic.domain.model;

import lombok.Data;

/**
 * 元器件类型实体（聚合根）
 */
@Data
public class ComponentType {
    private Long id;
    private String name;
    private String model; // 唯一标识
    private Long supplierId;
    private Double unitPrice;
    private String image;
    private String parameters; // JSON格式存储参数
    private Supplier supplier; // 关联供应商
}

