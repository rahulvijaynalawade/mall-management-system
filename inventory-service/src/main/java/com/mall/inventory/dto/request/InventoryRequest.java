package com.mall.inventory.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record InventoryRequest(

        @NotNull(message = "Product ID is required")
        @Min(1)
        Long productId,

        @NotNull(message = "Quantity is required")
        @Min(0)
        Integer availableQuantity

) {}