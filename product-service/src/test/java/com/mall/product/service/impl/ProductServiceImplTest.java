package com.mall.product.service.impl;

import com.mall.product.dto.request.ProductRequest;
import com.mall.product.dto.response.ProductResponse;
import com.mall.product.entity.Product;
import com.mall.product.repository.ProductRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductServiceImpl productService;

    @Test
    void shouldCreateProductSuccessfully() {

        ProductRequest request = new ProductRequest(
                "Samsung Phone",
                "Samsung smartphone",
                new BigDecimal("79999.00"),
                25,
                "Electronics"
        );

        Product savedProduct = Product.builder()
                .id(1L)
                .name("Samsung Phone")
                .description("Samsung smartphone")
                .price(new BigDecimal("79999.00"))
                .stockQuantity(25)
                .category("Electronics")
                .active(true)
                .build();

        when(productRepository.save(any(Product.class)))
                .thenReturn(savedProduct);

        ProductResponse response =
                productService.createProduct(request);

        assertNotNull(response);
        assertEquals(1L, response.id());
        assertEquals("Samsung Phone", response.name());

        verify(productRepository, times(1))
                .save(any(Product.class));
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(productRepository.findById(999L))
                .thenReturn(Optional.empty());

        assertThrows(
                com.mall.product.exception.ProductNotFoundException.class,
                () -> productService.getProductById(999L)
        );

        verify(productRepository, times(1))
                .findById(999L);
    }
}