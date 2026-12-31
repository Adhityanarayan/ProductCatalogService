package com.example.productcatalogservice.models;

import com.example.productcatalogservice.repositories.CategoryRepository;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
public class Category extends BaseModel{
    private String name;
    private String description;
    @OneToMany(mappedBy = "category")
    private List<Product> products;

    public Category() {

    }

    public static CategoryBuilder getBuilder() {
        return new CategoryBuilder();
    }

    private Category(CategoryBuilder builder) {
        this.name = builder.name;
        this.description = builder.description;
//        this.products = List.copyOf(builder.products); //defensive copy
        this.setId(builder.Id);
    }

    @Getter
    public static class CategoryBuilder {
        private Long Id;
        private String name;
        private String description;
        private List<Product> products;

        public CategoryBuilder setId(Long Id){
            this.Id = Id;
            return this;
        }
        public CategoryBuilder setName(String name) {
            this.name = name;
            return this;
        }
        public CategoryBuilder setDescription(String description) {
            this.description = description;
            return this;
        }
        public CategoryBuilder setProducts(List<Product> products) {
            this.products.addAll(products);
            return this;
        }

        public Category build() {
            return new Category(this);
        }

    }
}
