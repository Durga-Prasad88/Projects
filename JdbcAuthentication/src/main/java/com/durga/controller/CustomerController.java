package com.durga.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.durga.entity.Customer;
import com.durga.service.CustomerService;

@Controller
@RequestMapping("/auth")
public class CustomerController {
	
	@Autowired
	private CustomerService cs;
	
	@Autowired
    private AuthenticationManager am;
	
	@PostMapping("/register")
	public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer){
		Customer addedCustomer=cs.saveCustomer(customer);
		return new ResponseEntity<>(addedCustomer,HttpStatus.CREATED);
	}
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody Customer c) {
	    try {
	        // Authenticate using Spring Security
	        Authentication auth = am.authenticate(
	                new UsernamePasswordAuthenticationToken(c.getCemail(), c.getCpwd())
	        );

	        if (auth.isAuthenticated()) {
	            return ResponseEntity.ok("Welcome " + c.getCemail());
	        } else {
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login Failed");
	        }
	    } catch (BadCredentialsException ex) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
	    }
	}


}
