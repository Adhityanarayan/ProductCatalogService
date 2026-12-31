package com.example.productcatalogservice.services;

import com.example.productcatalogservice.models.Category;

import java.util.List;

public interface ICategoryService {
    Category getCategoryDetailsById(Long Id);
    List<Category> getAllCategories();
    Category addCategory(Category category);
}
