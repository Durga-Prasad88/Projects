package com.narayana;

abstract class Animal {
 abstract void makeSound();
 public static final int n=10;
 void eat() {
     System.out.println("Animal is eating...");
 }
}
class Dog extends Animal {	
 void makeSound() {
     System.out.println("Woof! Woof!");
 }
}
public class Main {
 public static void main(String[] args) {
     Animal a = new Dog();  
     a.makeSound();        
     a.eat(); 
 }
}

