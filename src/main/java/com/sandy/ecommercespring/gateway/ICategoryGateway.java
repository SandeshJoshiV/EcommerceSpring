package com.sandy.ecommercespring.gateway;

import com.sandy.ecommercespring.dto.CategoryDTO;

import java.io.IOException;
import java.util.List;

public interface ICategoryGateway {
        List<CategoryDTO> getAllCategories() throws IOException;
}
