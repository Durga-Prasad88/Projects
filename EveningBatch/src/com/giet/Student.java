package com.giet;

public class Student {
	int rollno;
	String name;
	String dep;
	Student(int rollno,String name,String dep){
		this.rollno=rollno;
		this.name=name;
		this.dep=dep;
	}
	public String toString() {
		return rollno+" "+name+" "+dep;
	}

}
