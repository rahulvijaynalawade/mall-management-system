
package com.mall.product.dto.response;

public record InventoryResponse(
        Long productId,
        Integer availableQuantity,
        Integer reservedQuantity,
        boolean inStock
) {}
