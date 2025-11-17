package com.electronic.application.service;

import com.electronic.domain.model.Supplier;
import com.electronic.domain.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getAllSuppliers() {
        return supplierRepository.findAll();
    }

    public Supplier getSupplierById(Long id) {
        return supplierRepository.findById(id);
    }

    @Transactional
    public void createSupplier(Supplier supplier) {
        supplierRepository.save(supplier);
    }

    @Transactional
    public void updateSupplier(Supplier supplier) {
        supplierRepository.update(supplier);
    }

    @Transactional
    public void deleteSupplier(Long id) {
        supplierRepository.delete(id);
    }
}

