package com.giet.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;

import com.giet.config.WebClient;
import com.giet.config.WebClient.ZohoProperties;
import com.giet.dto.LeadDto;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
@Slf4j
public class ZohoService {

    private final WebClient zohoWebClient;
    private final ZohoProperties zohoProperties;

    /**
     * Get access token using refresh token (OAuth 2.0).
     */
    public Mono<String> getAccessToken() {
        String tokenUrl = zohoProperties.getAuthUrl() + "/oauth/v2/token";

        Map<String, String> formData = new HashMap<>();
        formData.put("refresh_token", zohoProperties.getRefreshToken());
        formData.put("client_id", zohoProperties.getClientId());
        formData.put("client_secret", zohoProperties.getClientSecret());
        formData.put("grant_type", "refresh_token");

        return WebClient.create()
                .post()
                .uri(tokenUrl)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .bodyValue(buildFormBody(formData))
                .retrieve()
                .bodyToMono(Map.class)
                .map(resp -> (String) resp.get("access_token"));
    }

    private String buildFormBody(Map<String, String> data) {
        StringBuilder sb = new StringBuilder();
        data.forEach((k, v) -> {
            if (sb.length() > 0) {
                sb.append("&");
            }
            sb.append(k).append("=").append(v);
        });
        return sb.toString();
    }

    /**
     * Get list of leads from Zoho CRM.
     */
    public Mono<Map> getLeads() {
        return getAccessToken()
                .flatMap(token ->
                        zohoWebClient.get()
                                .uri("/crm/v2/Leads")
                                .header("Authorization", "Zoho-oauthtoken " + token)
                                .retrieve()
                                .bodyToMono(Map.class)
                );
    }

    /**
     * Create a lead in Zoho CRM.
     */
    public Mono<Map> createLead(LeadDto leadDto) {
        return getAccessToken()
                .flatMap(token -> {
                    Map<String, Object> leadMap = new HashMap<>();
                    leadMap.put("Last_Name", leadDto.getLastName());
                    leadMap.put("First_Name", leadDto.getFirstName());
                    leadMap.put("Email", leadDto.getEmail());
                    leadMap.put("Company", leadDto.getCompany());
                    leadMap.put("Phone", leadDto.getPhone());

                    Map<String, Object> payload = new HashMap<>();
                    payload.put("data", List.of(leadMap));

                    return zohoWebClient.post()
                            .uri("/crm/v2/Leads")
                            .header("Authorization", "Zoho-oauthtoken " + token)
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(payload)
                            .retrieve()
                            .bodyToMono(Map.class);
                });
    }
}
