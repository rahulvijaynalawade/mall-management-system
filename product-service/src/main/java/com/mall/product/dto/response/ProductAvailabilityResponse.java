
package com.mall.product.dto.response;

public record ProductAvailabilityResponse(
        ProductResponse product,
        InventoryResponse inventory
) {}
