package com.giet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class User {
	
	@GetMapping("/page/{name}")
	@ResponseBody
	public String display(@PathVariable String name) {
		String w="welcome to our website";
		return w+" "+ name;
	}

}
