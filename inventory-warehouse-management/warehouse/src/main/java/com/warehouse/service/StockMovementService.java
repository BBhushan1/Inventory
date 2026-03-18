package com.warehouse.service;

import com.warehouse.dto.request.StockTransferRequest;
import com.warehouse.dto.response.StockMovementResponse;
import com.warehouse.entity.Inventory;
import com.warehouse.entity.Item;
import com.warehouse.entity.StockMovement;
import com.warehouse.entity.Warehouse;
import com.warehouse.entity.enums.TransferStatus;
import com.warehouse.exception.InsufficientStockException;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.mapper.EntityMapper;
import com.warehouse.repository.InventoryRepository;
import com.warehouse.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StockMovementService {

    private final StockMovementRepository stockMovementRepository;
    private final InventoryRepository inventoryRepository;
    private final WarehouseService warehouseService;
    private final ItemService itemService;
    private final StockMovementRecorder recorder;

    @Transactional
    public StockMovementResponse transferStock(StockTransferRequest request) {
        Warehouse source = warehouseService.findWarehouseEntityById(request.getSourceWarehouseId());
        Warehouse destination = warehouseService.findWarehouseEntityById(request.getDestinationWarehouseId());
        Item item = itemService.findItemEntityById(request.getItemId());

        StockMovement movement = StockMovement.builder()
                .sourceWarehouse(source)
                .destinationWarehouse(destination)
                .item(item)
                .quantity(request.getQuantity())
                .transferStatus(TransferStatus.INITIATED)
                .build();

        try {
            Inventory sourceInventory = inventoryRepository
                    .findByWarehouseIdAndItemId(source.getId(), item.getId())
                    .orElseThrow(() -> new InsufficientStockException(
                            "No stock found for item '" + item.getName() + "' in source warehouse '" + source.getName() + "'"));

            if (sourceInventory.getQuantity() < request.getQuantity()) {
                throw new InsufficientStockException(
                        "Insufficient stock in source warehouse. Available: "
                                + sourceInventory.getQuantity() + ", Requested: " + request.getQuantity());
            }

            sourceInventory.setQuantity(sourceInventory.getQuantity() - request.getQuantity());
            inventoryRepository.save(sourceInventory);

            Inventory destInventory = inventoryRepository
                    .findByWarehouseIdAndItemId(destination.getId(), item.getId())
                    .orElseGet(() -> Inventory.builder()
                            .warehouse(destination)
                            .item(item)
                            .quantity(0)
                            .build());

            destInventory.setQuantity(destInventory.getQuantity() + request.getQuantity());
            inventoryRepository.save(destInventory);

            movement.setTransferStatus(TransferStatus.COMPLETED);
            return EntityMapper.toStockMovementResponse(stockMovementRepository.save(movement));

        } catch (InsufficientStockException ex) {
            movement.setTransferStatus(TransferStatus.FAILED);
            recorder.save(movement);
            throw ex;
        }
    }

    public StockMovementResponse getTransferById(Long id) {
        StockMovement movement = stockMovementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transfer not found with id: " + id));
        return EntityMapper.toStockMovementResponse(movement);
    }

    public List<StockMovementResponse> getTransfersByWarehouse(Long warehouseId) {
        warehouseService.findWarehouseEntityById(warehouseId);
        return stockMovementRepository.findByWarehouseId(warehouseId)
                .stream()
                .map(EntityMapper::toStockMovementResponse)
                .collect(Collectors.toList());
    }

    public List<StockMovementResponse> getAllTransfers() {
        return stockMovementRepository.findAll()
                .stream()
                .map(EntityMapper::toStockMovementResponse)
                .collect(Collectors.toList());
    }
}