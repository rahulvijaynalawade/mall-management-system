package com.mall.inventory.service;

import com.mall.inventory.dto.request.InventoryRequest;
import com.mall.inventory.dto.response.InventoryResponse;

public interface InventoryService {

    InventoryResponse createInventory(InventoryRequest request);

    InventoryResponse getInventoryByProductId(Long productId);
}