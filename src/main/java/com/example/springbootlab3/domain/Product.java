package com.example.springbootlab3.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import com.example.springbootlab3.domain.Product;

@Entity
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long product_Id;

    private String product_Description;

    private double product_Price;

        @ManyToOne(optional = false)
        @JoinColumn(name = "category_Id")
        @JsonBackReference
        private Category category;

        public Product() {}

    public Product(String product_Description, double product_Price){
            this.product_Description = product_Description;
            this.product_Price = product_Price;
    }



    public Long getProduct_Id() {
        return product_Id;
    }

    public void setProduct_Id(Long product_Id) {
        this.product_Id = product_Id;
    }

    public String getProduct_Description() {
        return product_Description;
    }

    public void setProduct_Description(String product_Description) {
        this.product_Description = product_Description;
    }

    public double getProduct_Price() {
        return product_Price;
    }

    public void setProduct_Price(double product_Price) {
        this.product_Price = product_Price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
