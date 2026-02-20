package com.sandy.ecommercespring.services;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;

import java.io.IOException;
import java.util.List;

public interface ICategoryService {
    List<CategoryDTO> getAllCategories() throws IOException;
    List<ProductDTO> getProductsByCategory(String categoryName) throws IOException;
    ProductDTO getProductById(Long productId) throws IOException;
}
