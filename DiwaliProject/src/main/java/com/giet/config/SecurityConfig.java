package com.giet.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF for testing / Postman
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/page/**").permitAll()       // Public endpoint
             
                .requestMatchers("/display").authenticated()
                .anyRequest().permitAll()
            )
            .httpBasic(); // Enable Basic Authentication (use credentials from application.properties)

        return http.build();
    }
}
