package com.giet.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeadDto {
    private String lastName;
    private String firstName;
    private String email;
    private String company;
    private String phone;
}

