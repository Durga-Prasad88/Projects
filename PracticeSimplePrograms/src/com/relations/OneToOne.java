package com.relations;

class Passport {
 private String passportNumber;

 public Passport(String passportNumber) {
     this.passportNumber = passportNumber;
 }

 public String getPassportNumber() {
     return passportNumber;
 }
}

class Citizen {
 private String name;
 private Passport passport;

 public Citizen(String name, Passport passport) {
     this.name = name;
     this.passport = passport;
 }

 public void display() {
     System.out.println("Citizen Name: " + name);
     System.out.println("Passport Number: " + passport.getPassportNumber());
 }
}

public class OneToOne {
 public static void main(String[] args) {
     Passport p = new Passport("P123456");
     Citizen c = new Citizen("Rajesh", p);
     c.display();
 }
}
