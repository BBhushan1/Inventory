package com.warehouse.repository;

import com.warehouse.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    @Query("SELECT sm FROM StockMovement sm WHERE sm.sourceWarehouse.id = :warehouseId OR sm.destinationWarehouse.id = :warehouseId")
    List<StockMovement> findByWarehouseId(@Param("warehouseId") Long warehouseId);
}
