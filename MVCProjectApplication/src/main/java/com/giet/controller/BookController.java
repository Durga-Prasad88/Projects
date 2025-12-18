package com.giet.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.giet.entity.Book;

@Controller
public class BookController {
	
	@GetMapping("/form")
	public ModelAndView createBook(ModelAndView mav) {
		Book b=new Book();
		mav.addObject("book", b);
		mav.setViewName("bookform");
		return mav;
	}
	
	@PostMapping("/save")
	public ModelAndView saveBook(@ModelAttribute("book") Book book) {
		System.out.println(book);
		ModelAndView mav=new ModelAndView("booksuccess");
		mav.addObject("book",book );
		return mav;
		
	}

}
