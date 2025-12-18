package com.durga.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class HelloController {
	
	@GetMapping("/{user}")
	public ResponseEntity<String> getMesssage(@PathVariable String user){
		String message="Welcome to the webpage  "+user;
		return ResponseEntity.ok(message);
	}

}
