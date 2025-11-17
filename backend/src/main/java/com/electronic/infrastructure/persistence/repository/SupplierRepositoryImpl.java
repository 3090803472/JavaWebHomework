package com.electronic.infrastructure.persistence.repository;

import com.electronic.domain.model.Supplier;
import com.electronic.domain.repository.SupplierRepository;
import com.electronic.infrastructure.persistence.mapper.SupplierMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class SupplierRepositoryImpl implements SupplierRepository {
    private final SupplierMapper supplierMapper;

    public SupplierRepositoryImpl(SupplierMapper supplierMapper) {
        this.supplierMapper = supplierMapper;
    }

    @Override
    public Supplier findById(Long id) {
        return supplierMapper.findById(id);
    }

    @Override
    public List<Supplier> findAll() {
        return supplierMapper.findAll();
    }

    @Override
    public void save(Supplier supplier) {
        supplierMapper.insert(supplier);
    }

    @Override
    public void update(Supplier supplier) {
        supplierMapper.update(supplier);
    }

    @Override
    public void delete(Long id) {
        supplierMapper.delete(id);
    }
}

