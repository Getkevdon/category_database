package com.example.springbootlab3.service;

import com.example.springbootlab3.domain.Category;
import com.example.springbootlab3.repository.CategoryRepository;
import com.example.springbootlab3.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public CategoryService(CategoryRepository categoryRepository, ProductRepository productRepository){
        this.categoryRepository=categoryRepository;
        this.productRepository= productRepository;
    }

    public List<Category> getAllCategories(){
        return categoryRepository.findAll();
    }

    public Category getCategoryById(Long category_id){
        return categoryRepository.findById(category_id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id " + category_id));
    }

    public Category createCategory(Category category){
        return categoryRepository.save(category);
    }

    @Transactional
    public void deleteCategory(Long category_id){
        if (!categoryRepository.existsById(category_id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id " + category_id);
        }

        long productCount = productRepository.countByCategoryId(category_id);
        if (productCount > 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Cannot delete category " + category_id + " because it still has " + productCount + " product(s).");
        }

        categoryRepository.deleteById(category_id);
    }
}
