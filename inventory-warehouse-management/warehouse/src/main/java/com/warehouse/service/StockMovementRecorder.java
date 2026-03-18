package com.warehouse.service;

import com.warehouse.entity.StockMovement;
import com.warehouse.repository.StockMovementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StockMovementRecorder {

    private final StockMovementRepository stockMovementRepository;

    /**
     * Saves a stock movement in a brand-new independent transaction.
     * This ensures a FAILED movement record is always persisted even when
     * the outer transfer transaction is rolled back.
     */
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public StockMovement save(StockMovement movement) {
        return stockMovementRepository.save(movement);
    }
}