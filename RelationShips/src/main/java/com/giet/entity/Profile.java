package com.giet.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Profile {
    @Id 
    @GeneratedValue(strategy =GenerationType.IDENTITY)
	private Integer id;
    
    private String address;
    
    @OneToOne(mappedBy = "profile")
    @JsonBackReference
    private User user;
}
