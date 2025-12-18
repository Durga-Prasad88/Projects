package com.giet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.giet.entity.Profile;
import com.giet.service.ProfileService;

@RestController
@RequestMapping("/Profile")
public class ProfileController {
	
	@Autowired
	private ProfileService profileService;
	
	@PostMapping("/save")
	public ResponseEntity<Profile> addUser(@RequestBody Profile profile) {

	    Profile savedProfile = profileService.addProfile(profile);

	    return ResponseEntity.status(HttpStatus.CREATED)
	                         .body(savedProfile);
	}

	@GetMapping("/all")
	public ResponseEntity<List<Profile>> getAllProfiles(){
		return ResponseEntity.ok(profileService.getAllProfiles());
	}

}
