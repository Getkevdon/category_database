package com.example.springbootlab3.api;

import com.example.springbootlab3.domain.Product;
import com.example.springbootlab3.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService){
        this.productService =productService;
    }
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @PostMapping("/categories/{category_Id}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProductByLibrary(@PathVariable Long category_Id, @RequestBody Product product){
        return productService.createProduct(category_Id, product);
    }

}
