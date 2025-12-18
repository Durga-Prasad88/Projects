package com.giet.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import lombok.Data;

@Configuration
public class WebClient {

    @Bean
    @ConfigurationProperties(prefix = "zoho")
    public ZohoProperties zohoProperties() {
        return new ZohoProperties();
    }

    @Bean
    public WebClient zohoWebClient(ZohoProperties props) {
        return WebClient.builder()
                .baseUrl(props.getBaseUrl())
                .build();
    }

    @Data
    public static class ZohoProperties {
        private String baseUrl;
        private String authUrl;
        private String clientId;
        private String clientSecret;
        private String redirectUri;
        private String refreshToken;
    }
}

