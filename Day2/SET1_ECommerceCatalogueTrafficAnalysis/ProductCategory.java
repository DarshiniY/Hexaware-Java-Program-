package com.ecommerce;

public class ProductCategory {

    String categoryName;

    ProductCategory left;
    ProductCategory right;

    public ProductCategory(String categoryName) {

        this.categoryName = categoryName;

        left = null;
        right = null;
    }
}