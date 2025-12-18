package com.narayana;

import java.util.Scanner;

public class Main1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		ItemType item=new ItemType();
		item.setName(sc.nextLine());
		item.setDeposit(sc.nextDouble());
		item.setCostPerDay(sc.nextDouble());
		item.display();

	}

}
