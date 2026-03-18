package com.warehouse.controller;

import com.warehouse.dto.request.StockTransferRequest;
import com.warehouse.dto.response.StockMovementResponse;
import com.warehouse.service.StockMovementService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@RequiredArgsConstructor
public class StockMovementController {

    private final StockMovementService stockMovementService;

    @PostMapping
    public ResponseEntity<StockMovementResponse> transferStock(@Valid @RequestBody StockTransferRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(stockMovementService.transferStock(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StockMovementResponse> getTransferById(@PathVariable Long id) {
        return ResponseEntity.ok(stockMovementService.getTransferById(id));
    }

    @GetMapping("/warehouse/{warehouseId}")
    public ResponseEntity<List<StockMovementResponse>> getTransfersByWarehouse(@PathVariable Long warehouseId) {
        return ResponseEntity.ok(stockMovementService.getTransfersByWarehouse(warehouseId));
    }

    @GetMapping
    public ResponseEntity<List<StockMovementResponse>> getAllTransfers() {
        return ResponseEntity.ok(stockMovementService.getAllTransfers());
    }
}
