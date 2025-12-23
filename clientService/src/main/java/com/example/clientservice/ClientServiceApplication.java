package com.example.clientservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Main application entry point for the Client microservice.
 * Enables service discovery via Consul.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class ClientServiceApplication {

    /**
     * Application bootstrap method.
     * @param arguments command line arguments passed at startup
     */
    public static void main(String[] arguments) {
        SpringApplication.run(ClientServiceApplication.class, arguments);
    }

}
