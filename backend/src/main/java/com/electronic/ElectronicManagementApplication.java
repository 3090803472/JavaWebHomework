package com.electronic;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.electronic.infrastructure.persistence.mapper")
public class ElectronicManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(ElectronicManagementApplication.class, args);
    }
}

