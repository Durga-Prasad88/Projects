package com.giet.controller;

import org.springframework.web.servlet.ModelAndView;

public class Book {
	
	public String show() {
		ModelAndView mav=new ModelAndView();
		mav.addObject("p", "welcome");
		return "welcome";
	}

}
