package com.shopify.shopifyProductService.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Getter
@Setter
public class ProductRequestDto {
    
    private String productName;
    private String description;
    private Double price;
    private Integer quantity; 
}
