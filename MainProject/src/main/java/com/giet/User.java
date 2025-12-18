package com.giet;

public class User {
	private Car car;
	
	User(Car car){
		this.car=car;
	}
	
     void show() {
		System.out.println("displayed");
		car.driver();
	}
     

}
