package com.platform.u20241h037.caseobservatory;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main entry point for the Observatory application.
 */
@EnableJpaAuditing
@SpringBootApplication
public class ObservatoryApplication {
    public static void main(String[] args) {
        SpringApplication.run(ObservatoryApplication.class, args);
    }

}
