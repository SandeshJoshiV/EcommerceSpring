package com.sandy.ecommercespring.configuration;

import com.sandy.ecommercespring.gateway.api.FakeStoreCategoryAPI;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
public class RetrofitConfig {

    @Bean
    public Retrofit retrofit(){
        // Configure Retrofit with the base URL and Gson converter
        // The base URL should end with a slash, and the endpoints in the API interface will be appended to this base URL
        // For example, if the base URL is "https://fakestoreapi.com/" and the endpoint in the API interface is "products/categories", the full URL for that endpoint will be "https://fakestoreapi.com/products/categories"
        return new Retrofit.Builder()
                .baseUrl("https://fakestoreapi.com/")
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }

    @Bean
    public FakeStoreCategoryAPI fakeStoreCategoryAPI(Retrofit retrofit){
        // Create an implementation of the API endpoints defined by the FakeStoreCategoryAPI interface using the Retrofit instance
        // Retrofit will generate an implementation of the FakeStoreCategoryAPI interface at runtime, which we can then use to make API calls
        return retrofit.create(FakeStoreCategoryAPI.class);

    }
}
