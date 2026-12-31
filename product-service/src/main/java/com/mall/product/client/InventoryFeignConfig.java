package com.mall.product.client;

import org.springframework.context.annotation.Bean;

import feign.Retryer;

public class InventoryFeignConfig {

    @Bean
    public Retryer inventoryRetryer() {

        return new Retryer.Default(
                200,    // Initial retry interval in milliseconds
                1000,   // Maximum retry interval
                3       // Maximum total attempts
        );
    }
}