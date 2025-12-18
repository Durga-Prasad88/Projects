package com.relations;
import java.util.*;

class Employee {
    private String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Department {
    private String name;
    private List<Employee> employees; 

    public Department(String name) {
        this.name = name;
        this.employees = new ArrayList<>();
    }

    public void addEmployee(Employee e) {
        employees.add(e);
    }

    public void display() {
        System.out.println("Department: " + name);
        System.out.println("Employees:");
        for (Employee e : employees) {
            System.out.println(" - " + e.getName());
        }
    }
}

public class OneToManyDemo {
    public static void main(String[] args) {
        Department d = new Department("IT");
        d.addEmployee(new Employee("Arun"));
        d.addEmployee(new Employee("Deepa"));
        d.addEmployee(new Employee("Kiran"));
        d.display();
    }
}
