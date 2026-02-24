package com.sandy.ecommercespring.gateway;

import com.google.gson.Gson;
import com.sandy.ecommercespring.dto.CategoryDTO;
import com.sandy.ecommercespring.dto.ProductDTO;
import com.sandy.ecommercespring.mappers.GetAllCategoriesMapper;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
public class OkhttpFakeStoreGateway implements IGateway {
    // Declare an OkHttpClient instance variable to be used for making HTTP requests
    // We will inject the OkHttpClient bean into the constructor of this class
    private final OkHttpClient client;
    // We will use the Gson library to parse the JSON responses from the Fake Store API and convert them to Java objects
    private final Gson gson = new Gson();

    public OkhttpFakeStoreGateway(OkHttpClient client) {
        this.client = client;
    }


    @Override
    public List<CategoryDTO> getAllCategories() throws IOException {
        HttpUrl url = HttpUrl.parse("https://fakestoreapi.com")
                .newBuilder()
                .addPathSegment("products")
                .addPathSegment("categories")
                .build();

        // Build the HTTP request
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        // Execute the request and get the response

        Response response = client.newCall(request).execute();

        if (response.body() == null) {
            throw new IOException("Failed to fetch categories from Fake Store API");
        }

        // Parse the JSON response and convert it to an array of strings
        // We will use the Gson library to parse the JSON response and convert it to an array of strings
        // Finally, we will map the array of category names to a list of CategoryDTO objects and return it

        String json = response.body().string();
        String[] categories = gson.fromJson(json, String[].class);
//        return Arrays.stream(categories)
//                .map(category -> CategoryDTO.builder()
//                        .name(category)
//                        .build())
//                .toList();
        // We can use a mapper class to convert the array of category names to a list of CategoryDTO objects
        // This allows us to keep the mapping logic separate from the gateway class and makes it easier to maintain and test
        return GetAllCategoriesMapper.toCategoryDTOList(List.of(categories));
    }

    @Override
    public List<ProductDTO> getProductsByCategory(String categoryName) throws IOException {

        HttpUrl url = HttpUrl.parse("https://fakestoreapi.com")
                .newBuilder()
                .addPathSegment("products")
                .addPathSegment("category")
                .addPathSegment(categoryName) // dynamic value
                .build();

        // Build request
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        Response response = client.newCall(request).execute();

        if (response.body() == null) {
            throw new IOException("Failed to fetch products for category: " + categoryName + " from Fake Store API");
        }

         String json = response.body().string();
        // Parse the JSON response and convert it to an array of ProductDTO objects
        // We will use the Gson library to parse the JSON response and convert it to an array of ProductDTO objects
        // Finally, we will convert the array of ProductDTO objects to a list and return it
         ProductDTO[] products = gson.fromJson(json, ProductDTO[].class);
         return Arrays.asList(products);
    }

    @Override
    public ProductDTO getProductById(Long productId) throws IOException {

        HttpUrl url = HttpUrl.parse("https://fakestoreapi.com")
                .newBuilder()
                .addPathSegment("products")
                .addPathSegment(productId.toString()) // dynamic value
                .build();

        // Build request
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        Response response = client.newCall(request).execute();

        if (response.body() == null) {
            throw new IOException("Failed to fetch product with ID: " + productId + " from Fake Store API");
        }

            String json = response.body().string();
        // Parse the JSON response and convert it to a ProductDTO object
        // We will use the Gson library to parse the JSON response and convert it to a Product
        // Finally, we will return the ProductDTO object
         return gson.fromJson(json, ProductDTO.class);
    }
}
