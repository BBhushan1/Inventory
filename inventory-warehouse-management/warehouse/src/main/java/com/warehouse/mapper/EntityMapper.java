package com.warehouse.mapper;

import com.warehouse.dto.response.InventoryResponse;
import com.warehouse.dto.response.ItemResponse;
import com.warehouse.dto.response.StockMovementResponse;
import com.warehouse.dto.response.WarehouseResponse;
import com.warehouse.entity.Inventory;
import com.warehouse.entity.Item;
import com.warehouse.entity.StockMovement;
import com.warehouse.entity.Warehouse;

public class EntityMapper {

    public static WarehouseResponse toWarehouseResponse(Warehouse warehouse) {
        return WarehouseResponse.builder()
                .id(warehouse.getId())
                .name(warehouse.getName())
                .location(warehouse.getLocation())
                .capacity(warehouse.getCapacity())
                .createdAt(warehouse.getCreatedAt())
                .build();
    }

    public static ItemResponse toItemResponse(Item item) {
        return ItemResponse.builder()
                .id(item.getId())
                .name(item.getName())
                .description(item.getDescription())
                .price(item.getPrice())
                .createdAt(item.getCreatedAt())
                .build();
    }

    public static InventoryResponse toInventoryResponse(Inventory inventory) {
        return InventoryResponse.builder()
                .id(inventory.getId())
                .warehouseId(inventory.getWarehouse().getId())
                .warehouseName(inventory.getWarehouse().getName())
                .itemId(inventory.getItem().getId())
                .itemName(inventory.getItem().getName())
                .quantity(inventory.getQuantity())
                .lastUpdated(inventory.getLastUpdated())
                .build();
    }

    public static StockMovementResponse toStockMovementResponse(StockMovement movement) {
        return StockMovementResponse.builder()
                .id(movement.getId())
                .sourceWarehouseId(movement.getSourceWarehouse().getId())
                .sourceWarehouseName(movement.getSourceWarehouse().getName())
                .destinationWarehouseId(movement.getDestinationWarehouse().getId())
                .destinationWarehouseName(movement.getDestinationWarehouse().getName())
                .itemId(movement.getItem().getId())
                .itemName(movement.getItem().getName())
                .quantity(movement.getQuantity())
                .transferStatus(movement.getTransferStatus())
                .createdAt(movement.getCreatedAt())
                .build();
    }
}
