package com.tienda.product_api.controller;

import com.tienda.product_api.dto.ProductRequestDto;
import com.tienda.product_api.dto.ProductResponseDto;
import com.tienda.product_api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponseDto createProduct(@Valid @RequestBody ProductRequestDto requestDto) {
        return productService.createProduct(requestDto);
    }

    @GetMapping
    public List<ProductResponseDto> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductResponseDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PutMapping("/{id}")
    public ProductResponseDto updateProduct(@PathVariable Long id,
            @Valid @RequestBody ProductRequestDto requestDto) {
        return productService.updateProduct(id, requestDto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Map<String, Boolean> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return Map.of("deleted", true);
    }

    @GetMapping("/fewest-consonants")
    public ProductResponseDto getProductWithFewestConsonants() {
        return productService.getProductWithFewestConsonants();
    }

    @GetMapping("/nearest-prime-to-lowest-price")
    public Integer getNearestPrimeToLowestPrice() {
        return productService.getNearestPrimeToLowestPrice();
    }

    @GetMapping("/total-quantity-recursive")
    public Integer getTotalQuantityRecursive() {
        return productService.getTotalQuantityRecursive();
    }

    @GetMapping("/search")
    public List<ProductResponseDto> searchProductsByName(@RequestParam String nombre) {
        return productService.searchProductsByName(nombre);
    }
}
