package com.durga.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.durga.entity.User;
import com.durga.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	@Autowired
	private UserService us;
	
	
	@PostMapping("/add")
	public ResponseEntity<User> SavedUser(@RequestBody User user) {
		User addUser= us.saveUser(user);
		return new ResponseEntity<>(addUser,HttpStatus.CREATED);
		
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<User>> getAllUsers() {
	    return us.getAllUsers()
	            .map(user -> new ResponseEntity<>(user, HttpStatus.OK))
	            .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}
	
	@PutMapping("/update/{id}")
	public ResponseEntity<User> updatedUser(@PathVariable Integer id,@RequestBody User user) {
		User updatedUser= us.updateDetails(id, user);
		return ResponseEntity.ok(updatedUser);
	}
	
	
	@GetMapping("/{email}")
	public ResponseEntity<User> userByEmail(@PathVariable("email") String uEmail){
		return us.findUserEmail(uEmail)
				.map(user-> new ResponseEntity<>(user,HttpStatus.OK))
				.orElseGet(()->new ResponseEntity<>(HttpStatus.NOT_FOUND));
	}
	
	@GetMapping("/user/{id}")
	public ResponseEntity<User> deleteById(@PathVariable int id){
		return us.findUserById(id)
				.map(user-> new ResponseEntity<>(user,HttpStatus.OK))
				.orElseGet(()-> new ResponseEntity<>(HttpStatus.NOT_FOUND));
		
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<User> deleteUser(@PathVariable int id) {
		User deletedUser=us.deleteUser(id);
		return new ResponseEntity<>(deletedUser,HttpStatus.OK);
	}

}
