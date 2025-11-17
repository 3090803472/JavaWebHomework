package com.electronic.interfaces.controller;

import com.electronic.application.dto.ApiResponse;
import com.electronic.application.service.ComponentTypeService;
import com.electronic.domain.model.ComponentType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/component-types")
@CrossOrigin(origins = "*")
public class ComponentTypeController {
    private final ComponentTypeService componentTypeService;

    public ComponentTypeController(ComponentTypeService componentTypeService) {
        this.componentTypeService = componentTypeService;
    }

    @GetMapping
    public ApiResponse<List<ComponentType>> getAllComponentTypes() {
        try {
            List<ComponentType> types = componentTypeService.getAllComponentTypes();
            return ApiResponse.success(types);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ApiResponse<ComponentType> getComponentTypeById(@PathVariable Long id) {
        try {
            ComponentType type = componentTypeService.getComponentTypeById(id);
            return ApiResponse.success(type);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping
    public ApiResponse<Void> createComponentType(@RequestBody ComponentType componentType) {
        try {
            componentTypeService.createComponentType(componentType);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ApiResponse<Void> updateComponentType(@PathVariable Long id, @RequestBody ComponentType componentType) {
        try {
            componentType.setId(id);
            componentTypeService.updateComponentType(componentType);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteComponentType(@PathVariable Long id) {
        try {
            componentTypeService.deleteComponentType(id);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}

