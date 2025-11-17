package com.electronic.domain.repository;

import com.electronic.domain.model.StockOutRecord;
import java.util.List;

/**
 * 取用记录仓储接口
 */
public interface StockOutRecordRepository {
    StockOutRecord findById(Long id);
    List<StockOutRecord> findByComponentTypeId(Long componentTypeId);
    List<StockOutRecord> findAll();
    void save(StockOutRecord record);
}

