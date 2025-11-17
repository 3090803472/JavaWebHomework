package com.electronic.application.service;

import com.electronic.domain.model.ComponentType;
import com.electronic.domain.repository.ComponentTypeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ComponentTypeService {
    private final ComponentTypeRepository componentTypeRepository;

    public ComponentTypeService(ComponentTypeRepository componentTypeRepository) {
        this.componentTypeRepository = componentTypeRepository;
    }

    public List<ComponentType> getAllComponentTypes() {
        return componentTypeRepository.findAll();
    }

    public ComponentType getComponentTypeById(Long id) {
        return componentTypeRepository.findById(id);
    }

    @Transactional
    public void createComponentType(ComponentType componentType) {
        ComponentType existing = componentTypeRepository.findByModel(componentType.getModel());
        if (existing != null) {
            throw new IllegalArgumentException("型号已存在");
        }
        componentTypeRepository.save(componentType);
    }

    @Transactional
    public void updateComponentType(ComponentType componentType) {
        componentTypeRepository.update(componentType);
    }

    @Transactional
    public void deleteComponentType(Long id) {
        componentTypeRepository.delete(id);
    }
}

