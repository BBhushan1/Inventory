package com.warehouse.service;

import com.warehouse.dto.request.StockAdjustmentRequest;
import com.warehouse.dto.response.InventoryResponse;
import com.warehouse.entity.Inventory;
import com.warehouse.entity.Item;
import com.warehouse.entity.Warehouse;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.mapper.EntityMapper;
import com.warehouse.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryRepository inventoryRepository;
    private final WarehouseService warehouseService;
    private final ItemService itemService;

    @Transactional
    public InventoryResponse addStock(Long warehouseId, StockAdjustmentRequest request) {
        Warehouse warehouse = warehouseService.findWarehouseEntityById(warehouseId);
        Item item = itemService.findItemEntityById(request.getItemId());

        Inventory inventory = inventoryRepository
                .findByWarehouseIdAndItemId(warehouseId, item.getId())
                .orElseGet(() -> Inventory.builder()
                        .warehouse(warehouse)
                        .item(item)
                        .quantity(0)
                        .build());

        inventory.setQuantity(inventory.getQuantity() + request.getQuantity());
        return EntityMapper.toInventoryResponse(inventoryRepository.save(inventory));
    }

    @Transactional
    public InventoryResponse removeStock(Long warehouseId, StockAdjustmentRequest request) {
        warehouseService.findWarehouseEntityById(warehouseId);
        itemService.findItemEntityById(request.getItemId());

        Inventory inventory = inventoryRepository
                .findByWarehouseIdAndItemId(warehouseId, request.getItemId())
                .orElseThrow(() -> new InsufficientStockException(
                        "No stock found for item id " + request.getItemId() + " in warehouse id " + warehouseId));

        if (inventory.getQuantity() < request.getQuantity()) {
            throw new InsufficientStockException(
                    "Insufficient stock. Available: " + inventory.getQuantity() + ", Requested: " + request.getQuantity());
        }

        inventory.setQuantity(inventory.getQuantity() - request.getQuantity());
        return EntityMapper.toInventoryResponse(inventoryRepository.save(inventory));
    }

    public InventoryResponse getStock(Long warehouseId, Long itemId) {
        warehouseService.findWarehouseEntityById(warehouseId);
        itemService.findItemEntityById(itemId);

        Inventory inventory = inventoryRepository
                .findByWarehouseIdAndItemId(warehouseId, itemId)
                .orElseThrow(() -> new InsufficientStockException(
                        "No stock found for item id " + itemId + " in warehouse id " + warehouseId));

        return EntityMapper.toInventoryResponse(inventory);
    }

    public List<InventoryResponse> getInventoryByWarehouse(Long warehouseId) {
        warehouseService.findWarehouseEntityById(warehouseId);
        return inventoryRepository.findByWarehouseId(warehouseId)
                .stream()
                .map(EntityMapper::toInventoryResponse)
                .collect(Collectors.toList());
    }
}
