package com.electronic.domain.model;

import lombok.Data;

/**
 * 供应商实体
 */
@Data
public class Supplier {
    private Long id;
    private String name;
    private String address;
    private String phone;
}

