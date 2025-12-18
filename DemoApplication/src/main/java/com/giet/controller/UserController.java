package com.giet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.giet.entity.UserData;
import com.giet.repository.UserRepository;

@RestController
public class UserController {
	
	@Autowired
	private UserRepository ur;
	
	@PostMapping("/add")
	public UserData addUser(@RequestBody UserData userdata) {
		UserData createUser= ur.save(userdata);
		return createUser;
	}
	

}
