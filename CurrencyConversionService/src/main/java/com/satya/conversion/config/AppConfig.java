package com.satya.conversion.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class AppConfig {

    @Bean
    @LoadBalanced  // 🔥 Enables Eureka service discovery for RestTemplate
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    @Bean
    @LoadBalanced   // 🔥 Enables service discovery via Eureka
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }
}
