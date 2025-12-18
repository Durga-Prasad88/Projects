package com.giet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import com.giet.entity.Employee;
import com.giet.repository.EmployeeRepository;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    // Show Add Form
    @GetMapping("/add")
    public ModelAndView addForm() {
        ModelAndView mav = new ModelAndView("add"); // add.html
        mav.addObject("employee", new Employee()); 
        return mav;
    }

    // Save New Employee
    @PostMapping("/save")
    public ModelAndView saveEmployee(@ModelAttribute Employee emp) {
        repo.save(emp);
        return new ModelAndView("redirect:/");
    }
   
    // Delete Employee by ID
    @GetMapping("/delete/{id}")
    public ModelAndView deleteEmployee(@PathVariable Long id) {
        repo.deleteById(id);
        return new ModelAndView("redirect:/");
    }
 // Show Home Page (List of Employees)
    @GetMapping("/")
    public ModelAndView home() {
        ModelAndView mav = new ModelAndView("index"); // index.html
        mav.addObject("list", repo.findAll());
        return mav;
    }
}
