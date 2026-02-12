package com.example.springbootlab3.repository;

import com.example.springbootlab3.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryId(Long category_Id);

    long countByCategoryId(Long category_Id);
}
