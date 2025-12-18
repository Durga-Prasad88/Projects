package com.giet;

import java.util.ArrayList;
import java.util.List;

public class StudentMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student(12,"goodStudent","CSE");
		Student s1=new Student(12,"goodStudent","CSE");
		List<Student> list=new ArrayList();
		list.add(s);
		list.add(s1);
		System.out.println(list);
	}

}
