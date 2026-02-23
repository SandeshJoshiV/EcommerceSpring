package com.sandy.ecommercespring.controllers;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.services.IService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("api/v1")
public class EcommerceController {

    private final IService categoryService;

    public EcommerceController(IService categoryService) {
        this.categoryService = categoryService;
    }

    @GetMapping("/categories")
    public ResponseEntity<List<CategoryDTO>> getAllCategories() throws IOException {
       List<CategoryDTO> result = categoryService.getAllCategories();
         return ResponseEntity.ok(result);
    }

    @GetMapping("/products/category/{categoryName}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategory(@PathVariable String categoryName) throws IOException {
        List<ProductDTO> result = categoryService.getProductsByCategory(categoryName);
        return  ResponseEntity.ok(result);
    }

    @GetMapping("/products/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long productId) throws IOException {
        ProductDTO result =  categoryService.getProductById(productId);
        // If the result is null, return a 404 Not Found response, otherwise return the product details with a 200 OK response
        // This allows the client to understand whether the requested product was found or not based on the HTTP status code.
        // notFound() is a static method that creates a ResponseEntity with a 404 Not Found status, and build() finalizes the response without a body.
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

}
