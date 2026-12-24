package com.mall.product.service;

import com.mall.product.dto.request.ProductRequest;
import com.mall.product.dto.request.ProductUpdateRequest;
import com.mall.product.dto.response.ProductAvailabilityResponse;
import com.mall.product.dto.response.ProductResponse;

import java.util.List;

public interface ProductService {

    ProductResponse createProduct(ProductRequest request);

    List<ProductResponse> getAllProducts();

    ProductResponse getProductById(Long id);

    ProductResponse updateProduct(Long id, ProductUpdateRequest request);

    void deleteProduct(Long id);

    List<ProductResponse> getProductsByCategory(String category);

    ProductAvailabilityResponse getProductAvailability(Long id);
}