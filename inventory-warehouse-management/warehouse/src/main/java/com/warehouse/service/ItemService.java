package com.warehouse.service;

import com.warehouse.dto.request.ItemRequest;
import com.warehouse.dto.request.UpdatePriceRequest;
import com.warehouse.dto.response.ItemResponse;
import com.warehouse.entity.Item;
import com.warehouse.exception.ResourceNotFoundException;
import com.warehouse.mapper.EntityMapper;
import com.warehouse.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public ItemResponse createItem(ItemRequest request) {
        Item item = Item.builder()
                .name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .build();
        return EntityMapper.toItemResponse(itemRepository.save(item));
    }

    public ItemResponse getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
        return EntityMapper.toItemResponse(item);
    }

    public List<ItemResponse> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .map(EntityMapper::toItemResponse)
                .collect(Collectors.toList());
    }

    public ItemResponse updateItemPrice(Long id, UpdatePriceRequest request) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
        item.setPrice(request.getPrice());
        return EntityMapper.toItemResponse(itemRepository.save(item));
    }

    // Helper for internal use
    public Item findItemEntityById(Long id) {
        return itemRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Item not found with id: " + id));
    }
}
