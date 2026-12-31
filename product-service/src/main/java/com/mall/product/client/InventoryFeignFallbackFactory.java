package com.mall.product.client;

import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;

import com.mall.product.exception.InventoryServiceUnavailableException;

@Component
public class InventoryFeignFallbackFactory implements FallbackFactory<InventoryFeignClient> {
    @Override
    public InventoryFeignClient create(Throwable cause) {
        return productId -> {
            throw new InventoryServiceUnavailableException("Inventory Service is temporarily unavailable. " + "Please try again later.", cause);
        };
    }
}