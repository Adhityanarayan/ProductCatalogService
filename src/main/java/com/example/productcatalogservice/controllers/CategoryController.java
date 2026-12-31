package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.CategoryDto;
import com.example.productcatalogservice.dtos.ProductDto;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @PostMapping()
    public ResponseEntity<CategoryDto> createProduct(@RequestBody CategoryDto categoryDto){
        Category category = from(categoryDto);
        Category output = categoryService.addCategory(category);
        return ResponseEntity.ok(from(output));
    }

    //Builder design pattern
    private Category from(CategoryDto categoryDto) {
        return new Category.CategoryBuilder()
                .setId(categoryDto.getId())
                .setName(categoryDto.getName())
                .setDescription(categoryDto.getDescription())
                .build();
    }

    private CategoryDto from(Category category) {
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setName(category.getName());
        categoryDto.setDescription(category.getDescription());
        categoryDto.setId(category.getId());
        return categoryDto;
    }
}
