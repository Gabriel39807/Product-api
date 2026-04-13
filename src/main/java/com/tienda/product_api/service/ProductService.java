package com.tienda.product_api.service;

import com.tienda.product_api.dto.ProductRequestDto;
import com.tienda.product_api.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {

    ProductResponseDto createProduct(ProductRequestDto requestDto);

    List<ProductResponseDto> getAllProducts();

    ProductResponseDto getProductById(Long id);

    ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto);

    void deleteProduct(Long id);

    ProductResponseDto getProductWithFewestConsonants();

    Integer getNearestPrimeToLowestPrice();

    Integer getTotalQuantityRecursive();

    List<ProductResponseDto> searchProductsByName(String nombre);
}