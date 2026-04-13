package com.tienda.product_api.repository;

import com.tienda.product_api.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNombreContainingIgnoreCase(String nombre);
}
