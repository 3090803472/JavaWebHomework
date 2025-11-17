package com.electronic.infrastructure.persistence.mapper;

import com.electronic.domain.model.ComponentType;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ComponentTypeMapper {
    ComponentType findById(@Param("id") Long id);
    ComponentType findByModel(@Param("model") String model);
    List<ComponentType> findAll();
    void insert(ComponentType componentType);
    void update(ComponentType componentType);
    void delete(@Param("id") Long id);
}

