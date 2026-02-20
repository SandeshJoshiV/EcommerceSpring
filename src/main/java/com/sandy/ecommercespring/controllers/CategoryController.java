package com.sandy.ecommercespring.controllers;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.services.ICategoryService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/v1")
public class CategoryController {

    private final ICategoryService categoryService;

    public CategoryController(ICategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public List<CategoryDTO> getAllCategories() throws IOException {
       return categoryService.getAllCategories();
    }

    @GetMapping("/products/category/{categoryName}")
    public List<ProductDTO> getProductsByCategory(@PathVariable String categoryName) throws IOException {
        return categoryService.getProductsByCategory(categoryName);
    }

    @GetMapping("/products/{productId}")
    public ProductDTO getProductById(@PathVariable Long productId) throws IOException {
        return categoryService.getProductById(productId);
    }

}
