package com.example.gatewayservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Primary entry point for the Gateway microservice.
 * Service registration and discovery handled through Consul.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class GatewayServiceApplication {

    /**
     * Main method to launch the Gateway application.
     * @param params startup arguments from command line
     */
    public static void main(String[] params) {
        SpringApplication.run(GatewayServiceApplication.class, params);
    }

}
