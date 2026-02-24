package com.sandy.ecommercespring.gateway;

import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.mappers.GetAllCategoriesMapper;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.List;

@Component
public class RestTemplateFakeStoreGateway implements IGateway {
    // Declare a RestTemplate instance variable to be used for making HTTP requests
    private final RestTemplate restTemplate;

    public RestTemplateFakeStoreGateway(RestTemplate restTemplate) {
        // Inject the RestTemplate bean
        // This allows us to use the RestTemplate for making HTTP requests
        this.restTemplate = restTemplate;
    }

    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        String[] response = restTemplate.getForObject("https://fakestoreapi.com/products/categories", String[].class);
        if (response == null) {
            throw new IOException("Failed to fetch categories from Fake Store API");
        }
        // Convert the array of category names to a list of CategoryDTO objects
        // We can use Java Streams to map each category name to a CategoryDTO object
        // We will use the builder pattern to create CategoryDTO objects, which allows us to easily set the name property
        // Finally, we will collect the results into a list and return it
//        return List.of(response).stream()
//                .map(category -> CategoryDTO.builder()
//                        .name(category)
//                        .build())
//                .toList();
        // We can also use a mapper class to convert the array of category names to a list of CategoryDTO objects,
        // which can help to keep our code clean and maintainable
        return GetAllCategoriesMapper.toCategoryDTOList(List.of(response));
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {
        String url = "https://fakestoreapi.com/products/category/" + categoryName;

        // The Fake Store API returns a list of products for a given category, so we can directly return the result as a list of ProductDTO objects
        // We will call the API method to get the products for the specified category and return the result.
        // We will use the getForObject method of RestTemplate to make a GET request to the specified URL and
        // retrieve the response as an array of ProductDTO objects
        ProductDTO[] response = restTemplate.getForObject(url, ProductDTO[].class);
        if (response == null) {
            throw new IOException("Failed to fetch products for category: " + categoryName + " from Fake Store API");
        }
        return List.of(response);
    }

    @Override
    public ProductDTO getProductById(Long productId) throws IOException {
        String url = "https://fakestoreapi.com/products/" + productId;
        ProductDTO response = restTemplate.getForObject(url, ProductDTO.class);
        if (response == null) {
            throw new IOException("Failed to fetch product with ID: " + productId + " from Fake Store API");
        }
        return response;
    }
}
