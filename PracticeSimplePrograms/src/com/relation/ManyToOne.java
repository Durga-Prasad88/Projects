package com.relation;

class Department {
    private String name;

    public Department(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class Employee {
    private String name;
    private Department department;

    public Employee(String name, Department department) {
        this.name = name;
        this.department = department;
    }

    public void display() {
        System.out.println("Employee: " + name + ", Department: " + department.getName());
    }
}

public class ManyToOne{
    public static void main(String[] args) {
        Department d = new Department("Finance");

        Employee e1 = new Employee("Ravi", d);
        Employee e2 = new Employee("Meena", d);
        Employee e3 = new Employee("Suresh", d);

        e1.display();
        e2.display();
        e3.display();
    }
}
