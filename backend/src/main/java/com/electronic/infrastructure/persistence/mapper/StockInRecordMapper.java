package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.StockInRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface StockInRecordMapper {
    StockInRecord findById(@Param("id") Long id);
    List<StockInRecord> findByComponentTypeId(@Param("componentTypeId") Long componentTypeId);
    List<StockInRecord> findAll();
    void insert(StockInRecord record);
}

