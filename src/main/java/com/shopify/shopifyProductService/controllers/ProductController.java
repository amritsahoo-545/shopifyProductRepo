package com.shopify.shopifyProductService.controllers;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RequestMethod;
//import org.springframework.context.annotation.Scope;
import org.springframework.web.bind.annotation.RestController;

import com.shopify.shopifyProductService.dtos.ProductRequestDto;
import com.shopify.shopifyProductService.dtos.ProductResponseDto;
import com.shopify.shopifyProductService.services.ProductService;

import lombok.AllArgsConstructor;
import lombok.experimental.PackagePrivate;

@RestController(value = "ProductController")
@RequestMapping("/products")
@AllArgsConstructor
//@Scope(value = "Singleton")
public class ProductController {
    
    private final ProductService productService;
    private static final Logger logger = LoggerFactory.getLogger(ProductController.class);

    @GetMapping
    public ResponseEntity<List<ProductResponseDto>> getAllProducts(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken
    ) {
        logger.info("In ProductController");
        logger.info("Fetching all products");
        List<ProductResponseDto> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<String> createProduct(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken,
        @RequestBody ProductRequestDto productDto
    ) {
        logger.info("In ProductController");
        logger.info("Creating product: {}", productDto.getProductName());
        productService.createProduct(productDto);
        return ResponseEntity.ok("Product created successfully");
    }
    @GetMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> getProductById(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken,
        @PathVariable Long productId
    ) {
        logger.info("In ProductController");
        logger.info("Fetching product with ID: {}", productId);
        ProductResponseDto product = productService.getProductById(productId);
        return ResponseEntity.ok(product);
    }

    @PostMapping("/feed")
    public ResponseEntity<String> feedProducts() {
        logger.info("In ProductController");
        logger.info("Feeding products");
        productService.feedProducts();
        return ResponseEntity.ok("Products fed successfully");
    }

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> updateProduct(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken,
        @PathVariable Long productId,
        @RequestBody ProductRequestDto productDto
    ) {
        logger.info("In ProductController");
        logger.info("Updating product with ID: {}", productId);
        ProductResponseDto updatedProduct = productService.updateProduct(productId, productDto);
        return ResponseEntity.ok(updatedProduct);
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<String> deleteProduct(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken,
        @PathVariable Long productId
    ) {
        logger.info("In ProductController");
        logger.info("Deleting product with ID: {}", productId);
        productService.deleteProduct(productId);
        return ResponseEntity.ok("Product deleted successfully");
    }

    @PatchMapping("/{productId}")
    public ResponseEntity<ProductResponseDto> patchProduct(
        @RequestHeader(required = false, value = "X-Shopify-Access-Token") String accessToken,
        @PathVariable Long productId,
        @RequestBody Map<String, Object> updates
    ) {
        logger.info("In ProductController");
        logger.info("Patching product with ID: {}", productId);
        ProductResponseDto patchedProduct = productService.patchProduct(productId, updates);
        return ResponseEntity.ok(patchedProduct);
    }
}
