package com.shopify.shopifyProductService.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.shopify.shopifyProductService.dtos.ProductRequestDto;
import com.shopify.shopifyProductService.dtos.ProductResponseDto;
import com.shopify.shopifyProductService.exceptions.ProductNotFoundException;

@Service(value = "ProductService")
public class ProductServiceImplDummy implements ProductService {

    private static final Logger logger = LoggerFactory.getLogger(ProductServiceImplDummy.class);
    private List<ProductResponseDto> products;

    public List<ProductResponseDto> getAllProducts() {
        logger.info("In ProductService");
        
        return products;
    }

    public void createProduct(ProductRequestDto productRequestDto) {
        logger.info("In ProductService");
        if (products == null) {
            products = new ArrayList<>();
        }
        products.add(new ProductResponseDto(
            (long) (products.size() + 1),
            productRequestDto.getProductName(),
            productRequestDto.getDescription(),
            productRequestDto.getPrice(),
            productRequestDto.getQuantity()
        ));
        logger.info("Product created: {}", productRequestDto.getProductName());
    }

    @Override
    public ProductResponseDto getProductById(Long productId) {
        logger.info("In ProductService");
        if (products != null) {
            return products.stream()
                .filter(product -> product.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
        }
        return null;
    }

    @Override
    public void feedProducts() {
        logger.info("In ProductService");
        products = new ArrayList<>();
        products.add(new ProductResponseDto(1L, "Product 1", "Description 1", 10.0, 100));
        products.add(new ProductResponseDto(2L, "Product 2", "Description 2", 20.0, 200));
        products.add(new ProductResponseDto(3L, "Product 3", "Description 3", 30.0, 300));
        logger.info("Products fed: {}", products.size());
    }

    @Override
    public ProductResponseDto updateProduct(Long productId, ProductRequestDto productDto) {
        logger.info("In ProductService");
        if (products != null) {
            ProductResponseDto existingProduct = products.stream()
                .filter(product -> product.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
            
            existingProduct.setProductName(productDto.getProductName());
            existingProduct.setDescription(productDto.getDescription());
            existingProduct.setPrice(productDto.getPrice());
            logger.info("Product updated: {}", existingProduct.getProductName());
            return existingProduct;
        } else {
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public void deleteProduct(Long productId) {
        logger.info("In ProductService");
        if (products != null) {
            boolean removed = products.removeIf(product -> product.getId().equals(productId));
            if (removed) {
                logger.info("Product deleted with ID: {}", productId);
            } else {
                logger.warn("Product not found for deletion with ID: {}", productId);
                throw new ProductNotFoundException("Product not found");
            }
        } else {
            logger.warn("No products available to delete with ID: {}", productId);
            throw new ProductNotFoundException("Product not found");
        }
    }

    @Override
    public ProductResponseDto patchProduct(Long productId, Map<String, Object> updates) {
        logger.info("In ProductService");
        if (products != null) {
            ProductResponseDto existingProduct = products.stream()
                .filter(product -> product.getId().equals(productId))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException("Product not found"));
            
            updates.forEach((key, value) -> {
                switch (key) {
                    case "productName":
                        existingProduct.setProductName((String) value);
                        break;
                    case "description":
                        existingProduct.setDescription((String) value);
                        break;
                    case "price":
                        existingProduct.setPrice((Double) value);
                        break;
                    default:
                        logger.warn("Unknown field: {}", key);
                }
            });
            logger.info("Product patched: {}", existingProduct.getProductName());
            return existingProduct;
        } else {
            throw new ProductNotFoundException("Product not found");
        }
    }
    
}
