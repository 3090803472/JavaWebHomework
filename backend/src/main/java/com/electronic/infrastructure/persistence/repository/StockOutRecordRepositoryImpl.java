package com.electronic.infrastructure.persistence.repository;

import com.electronic.domain.model.StockOutRecord;
import com.electronic.domain.repository.StockOutRecordRepository;
import com.electronic.infrastructure.persistence.mapper.StockOutRecordMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StockOutRecordRepositoryImpl implements StockOutRecordRepository {
    private final StockOutRecordMapper stockOutRecordMapper;

    public StockOutRecordRepositoryImpl(StockOutRecordMapper stockOutRecordMapper) {
        this.stockOutRecordMapper = stockOutRecordMapper;
    }

    @Override
    public StockOutRecord findById(Long id) {
        return stockOutRecordMapper.findById(id);
    }

    @Override
    public List<StockOutRecord> findByComponentTypeId(Long componentTypeId) {
        return stockOutRecordMapper.findByComponentTypeId(componentTypeId);
    }

    @Override
    public List<StockOutRecord> findAll() {
        return stockOutRecordMapper.findAll();
    }

    @Override
    public void save(StockOutRecord record) {
        stockOutRecordMapper.insert(record);
    }
}

