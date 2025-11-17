package com.electronic.infrastructure.persistence.repository;

import com.electronic.domain.model.ComponentType;
import com.electronic.domain.repository.ComponentTypeRepository;
import com.electronic.infrastructure.persistence.mapper.ComponentTypeMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComponentTypeRepositoryImpl implements ComponentTypeRepository {
    private final ComponentTypeMapper componentTypeMapper;

    public ComponentTypeRepositoryImpl(ComponentTypeMapper componentTypeMapper) {
        this.componentTypeMapper = componentTypeMapper;
    }

    @Override
    public ComponentType findById(Long id) {
        return componentTypeMapper.findById(id);
    }

    @Override
    public ComponentType findByModel(String model) {
        return componentTypeMapper.findByModel(model);
    }

    @Override
    public List<ComponentType> findAll() {
        return componentTypeMapper.findAll();
    }

    @Override
    public void save(ComponentType componentType) {
        componentTypeMapper.insert(componentType);
    }

    @Override
    public void update(ComponentType componentType) {
        componentTypeMapper.update(componentType);
    }

    @Override
    public void delete(Long id) {
        componentTypeMapper.delete(id);
    }
}

