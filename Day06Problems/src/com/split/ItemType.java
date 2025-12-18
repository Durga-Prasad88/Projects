package com.split;
class ItemType {
    private String name;
    private Double deposit;
    private Double costPerDay;

    public ItemType(String name, Double deposit, Double costPerDay) {
        this.name = name;
        this.deposit = deposit;
        this.costPerDay = costPerDay;
    }

  
    public String getName() {
        return name;
    }

    public Double getDeposit() {
        return deposit;
    }

    public Double getCostPerDay() {
        return costPerDay;
    }

   
    public void setName(String name) {
        this.name = name;
    }

    public void setDeposit(Double deposit) {
        this.deposit = deposit;
    }

    public void setCostPerDay(Double costPerDay) {
        this.costPerDay = costPerDay;
    }


    public void display() {
        System.out.println("Name:" + name);
        System.out.println("Deposit:" + deposit);
        System.out.println("Cost per day:" + costPerDay);
    }
}