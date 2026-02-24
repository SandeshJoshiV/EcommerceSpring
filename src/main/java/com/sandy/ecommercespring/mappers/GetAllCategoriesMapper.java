package com.sandy.ecommercespring.mappers;

import com.sandy.ecommercespring.dto.CategoryDTO;

import java.util.List;
import java.util.stream.Collectors;

public class GetAllCategoriesMapper {
    public static List<CategoryDTO> toCategoryDTOList(List<String> categories) {
        // Map each category name to a CategoryDTO and collect into a list
        // CategoryDTO has a constructor that takes a String name
        return categories.stream()
                .map(category -> new CategoryDTO(category))
                .collect(Collectors.toList());
    }

}
