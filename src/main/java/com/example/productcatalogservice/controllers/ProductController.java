package com.example.productcatalogservice.controllers;


import com.example.productcatalogservice.dtos.CategoryDto;
import com.example.productcatalogservice.dtos.ProductDto;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
/*
Object with Singleton scope is -> "bean"
Spring context - all these beans in spring application is preloaded here
 */

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private IProductService productService;

    @GetMapping
    public List<Product> getAllProducts(){
//        Product product = new Product();
//        product.setId(1L);
//        product.setName("Macbook");
//        product.setPrice(1000.00);
//        List<Product> products = new ArrayList<>();
//        products.add(product);
//        return products;
        List<Product> products = productService.getAllProducts();
        return products;
    }

    //@GetMapping("{Id}")
    public Product getProductByIdTest(Long Id){
        Product product = new Product();
        product.setId(Id);
        product.setName("Macbook " + Id);
        product.setPrice(1000.00);
        return product;
    }

    @GetMapping("{Id}")
    public Product getProductById(@PathVariable("Id") Long productId){
        Product product = productService.getProductDetailsById(productId);
        return product;
    }

    @PostMapping()
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto){
        Product product = from(productDto);
        Product output = productService.addProduct(product);
        return ResponseEntity.ok(from(output));
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setId(productDto.getId());
        product.setName(productDto.getName());
        product.setPrice(productDto.getPrice());
        product.setDescription(productDto.getDescription());
        if(productDto.getCategory() != null) {
            Category category = new Category();
            category.setName(productDto.getCategory().getName());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }
        return product;
    }

    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }

        return productDto;
    }
}
