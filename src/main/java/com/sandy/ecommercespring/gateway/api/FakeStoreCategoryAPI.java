package com.sandy.ecommercespring.gateway.api;

import com.sandy.ecommercespring.dto.ProductDTO;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

import java.io.IOException;
import java.util.List;


public interface FakeStoreCategoryAPI {
    @GET("products/categories")
    Call<List<String>> getAllFakeCategories() throws IOException;

    @GET("products/category/{categoryName}")
    Call<List<ProductDTO>> getAllFakeProductsByCategory(@Path("categoryName") String categoryName) throws IOException;

    @GET("products/{productId}")
    Call<ProductDTO> getFakeProductById(@Path("productId") Long productId) throws IOException;
}


