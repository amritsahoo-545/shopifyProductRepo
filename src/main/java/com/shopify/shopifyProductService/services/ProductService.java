package com.shopify.shopifyProductService.services;

import java.util.List;
import java.util.Map;

import com.shopify.shopifyProductService.dtos.ProductRequestDto;
import com.shopify.shopifyProductService.dtos.ProductResponseDto;

public interface ProductService {

    List<ProductResponseDto> getAllProducts();
    void createProduct(ProductRequestDto productRequestDto);
    ProductResponseDto getProductById(Long productId);
    void feedProducts();
    ProductResponseDto updateProduct(Long productId, ProductRequestDto productDto);
    void deleteProduct(Long productId);
    ProductResponseDto patchProduct(Long productId, Map<String, Object> updates);
}
