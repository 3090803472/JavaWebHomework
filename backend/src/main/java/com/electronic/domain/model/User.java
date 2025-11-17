package com.electronic.domain.model;

import lombok.Data;

/**
 * 用户实体
 */
@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String role; // ADMIN, USER
    private String phone;
    private String email;

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}

