package com.mall.product.service.impl;

import com.mall.product.client.InventoryFeignClient;



import com.mall.product.dto.request.ProductRequest;
import com.mall.product.dto.request.ProductUpdateRequest;
import com.mall.product.dto.response.InventoryResponse;
import com.mall.product.dto.response.ProductAvailabilityResponse;
import com.mall.product.dto.response.ProductResponse;
import com.mall.product.entity.Product;
import com.mall.product.exception.ProductNotFoundException;
import com.mall.product.mapper.ProductMapper;
import com.mall.product.repository.ProductRepository;
import com.mall.product.service.ProductService;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductServiceImpl implements ProductService {

    private final InventoryFeignClient inventoryFeignClient;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {

        Product product = ProductMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return ProductMapper.toResponse(savedProduct);
    }

    @Override
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    @Override
    public ProductResponse getProductById(Long id) {

        Product product = findProductOrThrow(id);
        return ProductMapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(Long id, ProductUpdateRequest request) {

        Product product = findProductOrThrow(id);

        product.setName(request.name());
        product.setDescription(request.description());
        product.setPrice(request.price());
        product.setStockQuantity(request.stockQuantity());
        product.setCategory(request.category());
        product.setActive(request.active());

        Product updatedProduct = productRepository.save(product);
        return ProductMapper.toResponse(updatedProduct);
    }

    @Override
    @Transactional
    public void deleteProduct(Long id) {

        Product product = findProductOrThrow(id);
        productRepository.delete(product);
    }

    @Override
    public List<ProductResponse> getProductsByCategory(String category) {

        return productRepository.findByCategoryIgnoreCase(category)
                .stream()
                .map(ProductMapper::toResponse)
                .toList();
    }

    private Product findProductOrThrow(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Product not found with ID: " + id));
    }



    @Override
    public ProductAvailabilityResponse getProductAvailability(Long id) {

        // Get product from Product Database
        ProductResponse product = getProductById(id);

        // Communicate with Inventory Service
        InventoryResponse inventory = inventoryFeignClient.getInventory(id);

        // Combine both responses
        return new ProductAvailabilityResponse(product, inventory);
    }

}