package com.electronic.infrastructure.persistence.repository;

import com.electronic.domain.model.StockInRecord;
import com.electronic.domain.repository.StockInRecordRepository;
import com.electronic.infrastructure.persistence.mapper.StockInRecordMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StockInRecordRepositoryImpl implements StockInRecordRepository {
    private final StockInRecordMapper stockInRecordMapper;

    public StockInRecordRepositoryImpl(StockInRecordMapper stockInRecordMapper) {
        this.stockInRecordMapper = stockInRecordMapper;
    }

    @Override
    public StockInRecord findById(Long id) {
        return stockInRecordMapper.findById(id);
    }

    @Override
    public List<StockInRecord> findByComponentTypeId(Long componentTypeId) {
        return stockInRecordMapper.findByComponentTypeId(componentTypeId);
    }

    @Override
    public List<StockInRecord> findAll() {
        return stockInRecordMapper.findAll();
    }

    @Override
    public void save(StockInRecord record) {
        stockInRecordMapper.insert(record);
    }
}

