package com.warehouse.dto.response;

import lombok.Builder;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Builder
public class InventoryResponse {
    private Long id;
    private Long warehouseId;
    private String warehouseName;
    private Long itemId;
    private String itemName;
    private Integer quantity;
    private LocalDateTime lastUpdated;
}
