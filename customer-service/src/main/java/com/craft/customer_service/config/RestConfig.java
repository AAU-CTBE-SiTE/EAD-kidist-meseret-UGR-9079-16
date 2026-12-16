
package com.craft.customer_service.config;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;
import org.springframework.web.client.RestClient;

@Configuration
public class RestConfig {

    // Normal builder: used by Eureka for direct communication.
    @Bean
    @Primary
    @Scope("prototype")
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    // Load-balanced builder: used for communication with other services.
    @Bean
    @LoadBalanced
    @Scope("prototype")
    public RestClient.Builder loadBalancedRestClientBuilder() {
        return RestClient.builder();
    }

    // Use the load-balanced builder for Order Service.
    @Bean
    public RestClient orderRestClient(
            @LoadBalanced RestClient.Builder builder) {
        return builder
                .baseUrl("http://order-service")
                .build();
    }
}
