
package com.mall.product.client;
import com.mall.product.dto.response.InventoryResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "inventory-service",
        configuration = InventoryFeignConfig.class,
        fallbackFactory = InventoryFeignFallbackFactory.class
)
public interface InventoryFeignClient {

    @GetMapping("/api/v1/inventory/{productId}")
    InventoryResponse getInventory(@PathVariable("productId") Long productId);
}
