package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.StockOutRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface StockOutRecordMapper {
    StockOutRecord findById(@Param("id") Long id);
    List<StockOutRecord> findByComponentTypeId(@Param("componentTypeId") Long componentTypeId);
    List<StockOutRecord> findAll();
    void insert(StockOutRecord record);
}

