package com.electronic.interfaces.controller;

import com.electronic.application.dto.ApiResponse;
import com.electronic.application.service.StockService;
import com.electronic.domain.model.Inventory;
import com.electronic.domain.model.StockInRecord;
import com.electronic.domain.model.StockOutRecord;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stock")
@CrossOrigin(origins = "*")
public class StockController {
    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/in")
    public ApiResponse<Void> stockIn(@RequestBody StockInRecord record) {
        try {
            stockService.stockIn(record);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @PostMapping("/out")
    public ApiResponse<Void> stockOut(@RequestBody StockOutRecord record) {
        try {
            stockService.stockOut(record);
            return ApiResponse.success(null);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/statistics/inventory")
    public ApiResponse<List<Inventory>> getAllInventory() {
        try {
            List<Inventory> inventory = stockService.getAllInventory();
            return ApiResponse.success(inventory);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }

    @GetMapping("/statistics/history")
    public ApiResponse<List<Inventory>> getInventoryHistory(@RequestParam Long componentTypeId) {
        try {
            List<Inventory> history = stockService.getInventoryHistory(componentTypeId);
            return ApiResponse.success(history);
        } catch (Exception e) {
            return ApiResponse.error(e.getMessage());
        }
    }
}

