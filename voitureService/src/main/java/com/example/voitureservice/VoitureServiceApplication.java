package com.example.voitureservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

/**
 * Core application class for the Voiture (Car) microservice.
 * Uses Consul for service discovery capabilities.
 */
@SpringBootApplication
@EnableDiscoveryClient
public class VoitureServiceApplication {

    /**
     * Entry point to start the Voiture service.
     * @param cmdArgs arguments provided via command line
     */
    public static void main(String[] cmdArgs) {
        SpringApplication.run(VoitureServiceApplication.class, cmdArgs);
    }

}
