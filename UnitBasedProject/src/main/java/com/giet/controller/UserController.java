package com.giet.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.giet.entity.User;
import com.giet.repository.UserRepository;

@RestController
public class UserController {
	
	@Autowired
	private UserRepository ur;
	
    @PostMapping("/addUser")
    public User addUser(@RequestBody User user) {
    	User addedUser=ur.save(user);
    	return addedUser; 	
    }
    
    @GetMapping("/allUsers")
    public List<User> getAllUsers(){
    	return ur.findAll();
    }
    
    @GetMapping("user/{id}")
    public User findUser(@PathVariable Integer id) {
    Optional<User> user= ur.findById(id);
    return user.orElse(null);
    }
    

}
