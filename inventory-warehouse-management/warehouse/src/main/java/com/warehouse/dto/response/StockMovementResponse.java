package com.warehouse.dto.response;

import com.warehouse.entity.enums.TransferStatus;
import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class StockMovementResponse {
    private Long id;
    private Long sourceWarehouseId;
    private String sourceWarehouseName;
    private Long destinationWarehouseId;
    private String destinationWarehouseName;
    private Long itemId;
    private String itemName;
    private Integer quantity;
    private TransferStatus transferStatus;
    private LocalDateTime createdAt;
}
