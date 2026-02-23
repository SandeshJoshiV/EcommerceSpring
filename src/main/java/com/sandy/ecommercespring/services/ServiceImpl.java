package com.sandy.ecommercespring.services;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.gateway.IGateway;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;

@Service
public class ServiceImpl implements IService {

    private final IGateway categoryGateway;

    public ServiceImpl(@Qualifier("restTemplateFakeStoreGateway") IGateway categoryGateway) {
        this.categoryGateway = categoryGateway;
    }


    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        return categoryGateway.getAllCategories();
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {
        return categoryGateway.getProductsByCategory(categoryName);
    }

    @Override
    public ProductDTO getProductById(Long productId) throws IOException {
        return categoryGateway.getProductById(productId);
    }
}
