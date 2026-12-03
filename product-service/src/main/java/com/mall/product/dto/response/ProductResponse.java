package com.mall.product.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProductResponse(

        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer stoSckQuantity,
        String category,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt

) {}