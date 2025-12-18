package com.giet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class WebController {
	
	@GetMapping("/page/{name}")
	@ResponseBody
	public String display(@PathVariable String name) {
		String w="welcome to our website";
		return w+" "+ name;
	}
	
	@GetMapping("/display")
	public ModelAndView getMessage() {
		ModelAndView mav=new ModelAndView();
		mav.addObject("msg", "welcome to my website");
		mav.setViewName("welcome");
		return mav;
	}
	
	

}
