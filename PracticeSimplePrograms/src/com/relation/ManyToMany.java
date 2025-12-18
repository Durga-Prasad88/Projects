package com.relation;
import java.util.*;

class Course {
    private String title;
    private List<Student> students;

    public Course(String title) {
        this.title = title;
        this.students = new ArrayList<>();
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public String getTitle() {
        return title;
    }

    public List<Student> getStudents() {
        return students;
    }
}

class Student {
    private String name;
    private List<Course> courses;

    public Student(String name) {
        this.name = name;
        this.courses = new ArrayList<>();
    }

    public void enroll(Course c) {
        courses.add(c);
        c.addStudent(this); 
    }

    public void display() {
        System.out.print("Student: " + name + " | Courses: ");
        for (Course c : courses) {
            System.out.print(c.getTitle() + " ");
        }
        System.out.println();
    }
}

public class ManyToMany {
    public static void main(String[] args) {
        Course java = new Course("Java");
        Course python = new Course("Python");

        Student s1 = new Student("Anu");
        Student s2 = new Student("Bala");

        s1.enroll(java);
        s1.enroll(python);
        s2.enroll(python);

        s1.display();
        s2.display();
    }
}
