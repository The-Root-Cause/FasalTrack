package com.therootcause.fasaltrack.server.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Global CORS configuration that allows every origin,
 * every header, and every HTTP method.
 * Suitable for development/testing only.
 */
@Configuration
public class CorsConfig {

    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")        // allow all endpoints
                        .allowedOriginPatterns("*") // allow all origins (use allowedOrigins("*") if on Spring <5.3)
                        .allowedMethods("*")       // allow all HTTP methods
                        .allowedHeaders("*")       // allow all headers
                        .allowCredentials(false)   // credentials optional, keep false for full wildcard
                        .maxAge(3600);         // cache preflight for 1 hour
            }
        };
    }
}
