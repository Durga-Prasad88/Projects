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
            // Disable CSRF for testing (important for Postman POST calls)
            .csrf(csrf -> csrf.disable())
            
            // Authorization rules for specific endpoints
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/addUser").permitAll()       // anyone can register
                .requestMatchers("/allUsers", "/user/**").authenticated() // must be authenticated
                .anyRequest().permitAll()
            )
            
            // Use HTTP Basic Auth for now
            .httpBasic(httpBasic -> {});

        return http.build();
    }
}
