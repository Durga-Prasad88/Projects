package com.stall;

public class StallCategory {
    private String name;
    private String detail;
    
    public StallCategory() {
        this.name = "Book";  
        this.detail = "All latest books are available under this category";
    }

    public StallCategory(String name, String detail) {
        this.name = name;
        this.detail = detail;
    }

    public String getName() {
        return name;
    }

    public String getDetail() {
        return detail;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDetail(String detail) {
        this.detail = detail;
    }

    public void display() {
        System.out.println("Details of the stall category:");
        System.out.println("Name:" + name);
        System.out.println("Detail:" + detail);
    }
}
