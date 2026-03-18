package com.warehouse.controller;

import com.warehouse.dto.request.StockAdjustmentRequest;
import com.warehouse.dto.response.InventoryResponse;
import com.warehouse.service.InventoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/warehouses/{warehouseId}/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;

    @PostMapping("/addStock")
    public ResponseEntity<InventoryResponse> addStock(
            @PathVariable Long warehouseId,
            @Valid @RequestBody StockAdjustmentRequest request) {
        return ResponseEntity.ok(inventoryService.addStock(warehouseId, request));
    }

    @PostMapping("/removeStock")
    public ResponseEntity<InventoryResponse> removeStock(
            @PathVariable Long warehouseId,
            @Valid @RequestBody StockAdjustmentRequest request) {
        return ResponseEntity.ok(inventoryService.removeStock(warehouseId, request));
    }

    @GetMapping("/item/{itemId}")
    public ResponseEntity<InventoryResponse> getStock(
            @PathVariable Long warehouseId,
            @PathVariable Long itemId) {
        return ResponseEntity.ok(inventoryService.getStock(warehouseId, itemId));
    }

    @GetMapping
    public ResponseEntity<List<InventoryResponse>> getInventoryByWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(inventoryService.getInventoryByWarehouse(warehouseId));
    }
}
