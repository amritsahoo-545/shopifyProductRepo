package com.shopify.shopifyProductService.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@AllArgsConstructor
@Getter
@Setter
public class ProductResponseDto {
    
    private Long id;
    private String productName;
    private String description;
    private Double price;
    private Integer quantity;
}
