package com.example.springbootlab3.domain;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String category_Name;

    @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Product> products = new ArrayList<>();

    public Category() {}

    public Category(String category_Name){
        this.category_Name = category_Name;
    }

    public void addProduct(Product product){
        products.add(product);
        product.setCategory(this);
    }

    public void removeProduct(Product product){
        products.remove(product);
        product.setCategory(null);
    }




    public Long getCategoryId() {
        return id;
    }

    public void setCategoryId(Long Id) {
        this.id = id;
    }

    public String getCategoryName() {
        return category_Name;
    }

    public void setCategoryName(String category_Name) {
        this.category_Name = category_Name;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
