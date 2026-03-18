package com.warehouse.controller;

import com.warehouse.dto.request.ItemRequest;
import com.warehouse.dto.request.UpdatePriceRequest;
import com.warehouse.dto.response.ItemResponse;
import com.warehouse.service.ItemService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/items")
@RequiredArgsConstructor
public class ItemController {

    private final ItemService itemService;

    @PostMapping
    public ResponseEntity<ItemResponse> createItem(@Valid @RequestBody ItemRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(itemService.createItem(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemResponse> getItemById(@PathVariable Long id) {
        return ResponseEntity.ok(itemService.getItemById(id));
    }

    @GetMapping
    public ResponseEntity<List<ItemResponse>> getAllItems() {
        return ResponseEntity.ok(itemService.getAllItems());
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<ItemResponse> updateItemPrice(
            @PathVariable Long id,
            @Valid @RequestBody UpdatePriceRequest request) {
        return ResponseEntity.ok(itemService.updateItemPrice(id, request));
    }
}
