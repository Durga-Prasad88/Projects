
package com.example.demo.controller;

import com.example.demo.repository.BookRepository;
import com.example.demo.entity.book;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/data")
public class BookController {
    
    @Autowired
    private BookRepository br;
    
    @PostMapping("/add")
    public book addBook(@RequestBody book bookData){
        return br.save(bookData);
    }
    
    
}
