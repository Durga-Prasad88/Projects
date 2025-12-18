package com.giet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.giet.entity.Profile;
import com.giet.entity.User;
import com.giet.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	private UserRepository userRepository;
	
    
    public User addUser(User user) {
    	Profile  profile =user.getProfile(); 
    	if(profile !=null) {
    		profile.setUser(user);
    	}
    	return userRepository.save(user);
    }
    
    public List<User> getAllUsers(){
    	return userRepository.findAll();
    }

}
