package com.example.productcatalogservice.services;

import com.example.productcatalogservice.models.Product;

import java.util.List;

public interface IProductService {
    Product getProductDetailsById(Long Id);
    List<Product> getAllProducts();
    Product addProduct(Product product);
}
