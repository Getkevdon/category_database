package com.example.springbootlab3.repository;

import com.example.springbootlab3.domain.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
