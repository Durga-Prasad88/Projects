package com.giet.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BhahubaliController {
	
	@GetMapping("/msg")
	public String displayMsg() {
		return "welcome to giet college";
	}

}
