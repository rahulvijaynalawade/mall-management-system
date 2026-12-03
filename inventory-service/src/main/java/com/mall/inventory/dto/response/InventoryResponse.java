package com.mall.inventory.dto.response;

public record InventoryResponse(

        Long productId,
        Integer availableQuantity,
        Integer reservedQuantity,
        boolean inStock

) {}