package com.durga.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
    
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())  // disable CSRF for REST APIs
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/admins/**").hasRole("ADMIN")  // only ADMIN can access
                .requestMatchers("/users/**").permitAll()        // anyone can access
                .anyRequest().authenticated()                    // everything else requires login
            )
            .httpBasic();  // enables Basic Authentication
        
        return http.build();
    }
}
