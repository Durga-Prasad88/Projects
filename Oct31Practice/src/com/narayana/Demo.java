package com.narayana;

class Employee{
	protected int id;
	protected String name;
	 
	 public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	 }
	 
	public String toString() {
		return id+" "+name;
	}
}
public class Demo {
	protected int id;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e=new Employee(45,"dhoni");
		System.out.println(e);
	}
}
