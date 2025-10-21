package com.codedecode.order.config;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class BeanConfig {


    @Bean
    @LoadBalanced
    public WebClient.Builder loadBalancedWebClientBuilder() {
        return WebClient.builder();
    }

    @Bean("restaurantWebClient")
    public WebClient restaurantWebClient(WebClient.Builder builder,
                                         @Value("${microservices.restaurant-service.url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean("foodItemWebClient")
    public WebClient foodItemWebClient(WebClient.Builder builder,
                                       @Value("${microservices.food-catalogue-service.url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }

    @Bean("userWebClient")
    public WebClient userWebClient(WebClient.Builder builder,
                                   @Value("${microservices.user-service.url}") String baseUrl) {
        return builder.baseUrl(baseUrl).build();
    }




}
