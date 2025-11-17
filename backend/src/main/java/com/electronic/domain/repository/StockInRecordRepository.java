package com.electronic.domain.repository;

import com.electronic.domain.model.StockInRecord;
import java.util.List;

/**
 * 入库记录仓储接口
 */
public interface StockInRecordRepository {
    StockInRecord findById(Long id);
    List<StockInRecord> findByComponentTypeId(Long componentTypeId);
    List<StockInRecord> findAll();
    void save(StockInRecord record);
}

