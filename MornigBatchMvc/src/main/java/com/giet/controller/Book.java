package com.giet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class Book {
	
	@GetMapping("/noon/{name}")
	@ResponseBody
	public String display(@PathVariable String name) {
		String s="this is not a possible things "+name;
		return s;
	}
	
	@GetMapping("/data")
	public ModelAndView show() {
		ModelAndView mav=new ModelAndView();
		mav.addObject("msg","giet is working");
		mav.setViewName("book");
		return mav;
	}
	
	
	

}
