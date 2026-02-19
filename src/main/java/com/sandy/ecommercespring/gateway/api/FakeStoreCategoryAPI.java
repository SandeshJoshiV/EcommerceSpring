package com.sandy.ecommercespring.gateway.api;

import retrofit2.Call;
import retrofit2.http.GET;

import java.io.IOException;
import java.util.List;


public interface FakeStoreCategoryAPI {
    @GET("products/categories")
    Call<List<String>> getAllFakeCategories() throws IOException;
}
