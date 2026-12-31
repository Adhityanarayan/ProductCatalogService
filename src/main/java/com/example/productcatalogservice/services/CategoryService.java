package com.example.productcatalogservice.services;

import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.repositories.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService implements ICategoryService{
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Category getCategoryDetailsById(Long Id) {
        return null;
    }

    @Override
    public List<Category> getAllCategories() {
        return List.of();
    }

    @Override
    public Category addCategory(Category category) {
        Optional<Category> optionalCategory = categoryRepository.findById(category.getId());
        if (optionalCategory.isPresent()) {
            throw new RuntimeException("Category with id "+category.getId() + " is already available");
        }
        return categoryRepository.save(category);
    }
}
