package com.seleniumexpress.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient restClient() {
        RestClient restClient = RestClient
                .builder()
                .baseUrl("http://localhost:8082/api/v1")
                .requestInterceptor(new RequestLoggingInterceptor())
                .build();
        return restClient;
    }
}
