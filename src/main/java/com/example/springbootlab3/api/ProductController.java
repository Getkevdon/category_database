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

    @GetMapping("/categories/{category_Id}/products")
    public List<Product> getProductsByCategory(@PathVariable("category_Id") Long category_Id){
        return productService.getProductsByCategory(category_Id);
    }

    @PostMapping("/categories/{category_Id}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProductByLibrary(@PathVariable Long category_Id, @RequestBody Product product){
        return productService.createProduct(category_Id, product);
    }

    @DeleteMapping("/products/{product_Id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long product_Id){
        productService.deleteProduct(product_Id);
    }

}
