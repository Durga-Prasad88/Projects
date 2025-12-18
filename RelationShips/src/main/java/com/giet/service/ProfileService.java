package com.giet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giet.entity.Profile;
import com.giet.repository.ProfileRepository;

@Service
public class ProfileService {
	
    @Autowired
	private ProfileRepository profileRepository;
	
    
    public Profile addProfile(Profile profile) {
    	return profileRepository.save(profile);
    }
    
    public List<Profile> getAllProfiles(){
    	return profileRepository.findAll();
    }
	
}
