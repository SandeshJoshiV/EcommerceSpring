package com.sandy.ecommercespring.gateway;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.gateway.api.FakeStoreAPI;
import com.sandy.ecommercespring.mappers.GetAllCategoriesMapper;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;

@Component
public class RetrofitFakeStoreGateway implements IGateway {
    private final FakeStoreAPI api;

    public RetrofitFakeStoreGateway(FakeStoreAPI api) {
        this.api = api;
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        // The Fake Store API returns a list of category names as strings, so we need to convert them to CategoryDTO objects
        List<String> categories = api.getAllFakeCategories().execute().body();
        //
        if(categories == null) {
            throw new IOException("Failed to fetch categories from Fake Store API");
        }
        // Convert the list of category names to a list of CategoryDTO objects
        // We can use Java Streams to map each category name to a CategoryDTO object
        // We will use the builder pattern to create CategoryDTO objects, which allows us to easily set the name property
        // Finally, we will collect the results into a list and return it
//        return categories.stream()
//                .map(category -> CategoryDTO.builder()
//                        .name(category)
//                        .build())
//                .toList();
        return GetAllCategoriesMapper.toCategoryDTOList(categories);

    }

    @Override
    public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {
        // The Fake Store API returns a list of products for a given category, so we can directly return the result as a list of ProductDTO objects
        // We will call the API method to get the products for the specified category and return the result
        List<ProductDTO> products = api.getAllFakeProductsByCategory(categoryName).execute().body();
        if(products == null) {
            throw new IOException("Failed to fetch products for category: " + categoryName + " from Fake Store API");
        }
        return products;
    }

    @Override
    public ProductDTO getProductById(Long productId) throws IOException {
        // The Fake Store API returns a product for a given product ID, so we can directly return the result as a ProductDTO object
        // We will call the API method to get the product for the specified product ID and return the result
        ProductDTO product = api.getFakeProductById(productId).execute().body();
        if(product == null) {
            throw new IOException("Failed to fetch product with ID: " + productId + " from Fake Store API");
        }
        return product;
    }

}
