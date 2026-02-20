package com.sandy.ecommercespring.configuration;

import com.sandy.ecommercespring.gateway.api.FakeStoreCategoryAPI;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Configuration
public class RetrofitConfig {
    // The base URL for the Fake Store API, which can be set as an environment variable
    private final String baseUrl;
    // how the below code works
    // The constructor of the RetrofitConfig class takes a String parameter called baseUrl, which is annotated with @Value("${FAKE_STORE_API_BASE_URL}").
    // This tells Spring to inject the value of the environment variable FAKE_STORE_API_BASE_URL into the baseUrl parameter
    // when creating an instance of the RetrofitConfig class. The injected value is then assigned to the private final field baseUrl,
    // which can be used later in the retrofit() method to configure the Retrofit instance with the correct base URL for the Fake Store API.
     public RetrofitConfig(@Value("${FAKE_STORE_API_BASE_URL}") String baseUrl) {
        this.baseUrl = baseUrl;
    }

    @Bean
    public Retrofit retrofit(){
        // Configure Retrofit with the base URL and Gson converter
        // The base URL should end with a slash, and the endpoints in the API interface will be appended to this base URL
        // For example, if the base URL is "https://fakestoreapi.com/" and the endpoint in the API interface is "products/categories", the full URL for that endpoint will be "https://fakestoreapi.com/products/categories"
        return new Retrofit.Builder()
                // We can use the @Value annotation to inject the value of an environment variable into a Spring bean. For example,
                // we can define an environment variable called FAKE_STORE_API_BASE_URL and then inject it into the Retrofit configuration like this:
                // @Value("${FAKE_STORE_API_BASE_URL}")
                // This will allow us to easily change the base URL for the Fake Store API without having to modify the code, which is especially useful for different environments (e.g., development, staging, production)
                .baseUrl(baseUrl)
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
