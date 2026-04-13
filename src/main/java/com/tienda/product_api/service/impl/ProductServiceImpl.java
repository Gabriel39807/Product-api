package com.tienda.product_api.service.impl;

import com.tienda.product_api.dto.ProductRequestDto;
import com.tienda.product_api.dto.ProductResponseDto;
import com.tienda.product_api.entity.Product;
import com.tienda.product_api.exception.ResourceNotFoundException;
import com.tienda.product_api.repository.ProductRepository;
import com.tienda.product_api.service.ProductService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponseDto createProduct(ProductRequestDto requestDto) {
        Product product = mapToEntity(requestDto);
        Product saved = productRepository.save(product);
        return mapToResponseDto(saved);
    }

    @Override
    public List<ProductResponseDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    @Override
    public ProductResponseDto getProductById(Long id) {
        Product product = findProductById(id);
        return mapToResponseDto(product);
    }

    @Override
    public ProductResponseDto updateProduct(Long id, ProductRequestDto requestDto) {
        Product product = findProductById(id);

        product.setNombre(requestDto.getNombre());
        product.setDescripcion(requestDto.getDescripcion());
        product.setPrecio(requestDto.getPrecio());
        product.setCantidad(requestDto.getCantidad());

        Product updated = productRepository.save(product);
        return mapToResponseDto(updated);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = findProductById(id);
        productRepository.delete(product);
    }

    @Override
    public ProductResponseDto getProductWithFewestConsonants() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            throw new ResourceNotFoundException("No hay productos registrados");
        }

        Product product = products.stream()
                .min(Comparator.comparingInt(p -> countConsonants(p.getNombre())))
                .orElseThrow(
                        () -> new ResourceNotFoundException("No se pudo calcular el producto con menos consonantes"));

        return mapToResponseDto(product);
    }

    @Override
    public Integer getNearestPrimeToLowestPrice() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            throw new ResourceNotFoundException("No hay productos registrados");
        }

        BigDecimal minPrice = products.stream()
                .map(Product::getPrecio)
                .min(BigDecimal::compareTo)
                .orElseThrow(() -> new ResourceNotFoundException("No se pudo obtener el menor precio"));

        int base = minPrice.intValue();

        if (base <= 2) {
            return 2;
        }

        int lower = base;
        int upper = base;

        while (true) {
            if (lower >= 2 && isPrime(lower)) {
                return lower;
            }
            if (isPrime(upper)) {
                return upper;
            }
            lower--;
            upper++;
        }
    }

    @Override
    public Integer getTotalQuantityRecursive() {
        List<Product> products = productRepository.findAll();

        if (products.isEmpty()) {
            return 0;
        }

        return sumRecursive(products, 0);
    }

    @Override
    public List<ProductResponseDto> searchProductsByName(String nombre) {
        return productRepository.findByNombreContainingIgnoreCase(nombre)
                .stream()
                .map(this::mapToResponseDto)
                .toList();
    }

    private Integer sumRecursive(List<Product> products, int index) {
        if (index >= products.size()) {
            return 0;
        }
        return products.get(index).getCantidad() + sumRecursive(products, index + 1);
    }

    private int countConsonants(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        String normalized = text.toLowerCase();
        int count = 0;

        for (char c : normalized.toCharArray()) {
            if (Character.isLetter(c) && "aeiou".indexOf(c) == -1) {
                count++;
            }
        }

        return count;
    }

    private boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }
        if (number == 2) {
            return true;
        }
        if (number % 2 == 0) {
            return false;
        }

        for (int i = 3; i <= Math.sqrt(number); i += 2) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado con id: " + id));
    }

    private Product mapToEntity(ProductRequestDto dto) {
        Product product = new Product();
        product.setNombre(dto.getNombre());
        product.setDescripcion(dto.getDescripcion());
        product.setPrecio(dto.getPrecio());
        product.setCantidad(dto.getCantidad());
        return product;
    }

    private ProductResponseDto mapToResponseDto(Product product) {
        return new ProductResponseDto(
                product.getId(),
                product.getNombre(),
                product.getDescripcion(),
                product.getPrecio(),
                product.getCantidad());
    }
}