package com.narayana;

public class ItemType {
	private String name;
	private Double deposit;
	private Double costPerDay;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Double getDeposit() {
		return deposit;
	}
	public void setDeposit(Double deposit) {
		this.deposit = deposit;
	}
	public Double getCostPerDay() {
		return costPerDay;
	}
	public void setCostPerDay(Double costPerDay) {
		this.costPerDay = costPerDay;
	}
	
	void display() {
		System.out.println("product"+name);
		System.out.println("money"+deposit);
		System.out.println("income"+costPerDay);
	}

}
