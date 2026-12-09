package com.mall.product.dto.request;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record ProductUpdateRequest(

        @NotBlank(message = "Product name is required")
        @Size(max = 150)
        String name,

        @Size(max = 1000)
        String description,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01")
        @Digits(integer = 10, fraction = 2)
        BigDecimal price,

        @NotNull(message = "Stock quantity is required")
        @Min(value = 0)
        Integer stockQuantity,

        @NotBlank(message = "Category is required")
        @Size(max = 100)
        String category,

        @NotNull(message = "Active status is required")
        Boolean active

) {}