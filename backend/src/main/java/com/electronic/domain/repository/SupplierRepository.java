package com.electronic.domain.repository;

import com.electronic.domain.model.Supplier;
import java.util.List;

/**
 * 供应商仓储接口
 */
public interface SupplierRepository {
    Supplier findById(Long id);
    List<Supplier> findAll();
    void save(Supplier supplier);
    void update(Supplier supplier);
    void delete(Long id);
}

