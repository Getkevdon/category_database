package com.example.springbootlab3.service;

import com.example.springbootlab3.domain.Category;
import com.example.springbootlab3.domain.Product;
import com.example.springbootlab3.repository.CategoryRepository;
import com.example.springbootlab3.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository){
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }


    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public List<Product> getProductsByCategory(Long category_Id){
        if (!categoryRepository.existsById(category_Id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id " + category_Id);
        }
        return productRepository.findByCategoryId(category_Id);
    }

    public Product createProduct(Long category_Id, Product product){
        Category category = categoryRepository.findById(category_Id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Category not found with id " + category_Id));

        product.setCategory(category);
        return productRepository.save(product);
    }

    public void deleteProduct(Long product_Id) {
        if(!productRepository.existsById(product_Id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Product not found with id " + product_Id);

        }
        productRepository.deleteById(product_Id);
    }
}
