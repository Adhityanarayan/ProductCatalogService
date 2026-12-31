package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.IProductService;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
class ProductControllerTest {

    @Autowired
    private ProductController productController;

    @MockBean
    private IProductService productService;

    @Test
    @Transactional
    public void TestGetProductById_WithValidId_ResultSuccessful() {
        //Arrange
        Long id = 1L;
        Product product = new Product();
        product.setId(id);
        product.setName("iPhone15");
        when(productService.getProductDetailsById(id)).thenReturn(product);

        //Act
        Product resultProduct =  productController.getProductById(id);

        //Assert
        assertNotNull(resultProduct);
        assertEquals(id, resultProduct.getId());
        assertEquals("iPhone15", resultProduct.getName());
    }
}