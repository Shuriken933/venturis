package com.venturis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * Venturis Application
 *
 * Main entry point for the Venturis backend application.
 * Provides REST APIs for futures market intelligence and predictions.
 *
 * @author Venturis Team
 * @version 1.0.0
 */
@SpringBootApplication
@EnableScheduling
public class VenturisApplication {

    /**
     * Main method to start the Spring Boot application
     *
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(VenturisApplication.class, args);
    }

}
