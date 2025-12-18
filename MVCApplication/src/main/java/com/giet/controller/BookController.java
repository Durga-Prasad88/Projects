package com.giet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class BookController {
	
	
	@GetMapping("/welcome")
	@ResponseBody
	public String  welcomeMsg()
	{
		String s="welcome to our website";
		
		return s;
	}
	

	@GetMapping("bye")
	public ModelAndView byeMsg()
	{
		
		ModelAndView mav=new ModelAndView();
		mav.addObject("msg","Good Bye");
		mav.setViewName("bye");
		
		return mav;
	}

}

