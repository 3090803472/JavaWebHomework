package com.electronic.domain.repository;

import com.electronic.domain.model.ComponentType;
import java.util.List;

/**
 * 元器件类型仓储接口
 */
public interface ComponentTypeRepository {
    ComponentType findById(Long id);
    ComponentType findByModel(String model);
    List<ComponentType> findAll();
    void save(ComponentType componentType);
    void update(ComponentType componentType);
    void delete(Long id);
}

