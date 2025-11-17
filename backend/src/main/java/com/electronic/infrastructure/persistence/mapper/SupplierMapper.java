package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.Supplier;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SupplierMapper {
    Supplier findById(@Param("id") Long id);
    List<Supplier> findAll();
    void insert(Supplier supplier);
    void update(Supplier supplier);
    void delete(@Param("id") Long id);
}

