package com.abstracts;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("List of Shapes:");
        System.out.println("1.Circle");
        System.out.println("2.Rectangle");
        System.out.println("3.Square");
        System.out.print("Enter your choice:\n");
        int choice = sc.nextInt();

        Shape shape = null;

        switch (choice) {
            case 1:
                System.out.print("Enter the radius of the Circle:\n");
                Float radius = sc.nextFloat();
                shape = new Circle(radius);
                break;

            case 2:
                System.out.print("Enter the length of the Rectangle:\n");
                Float length = sc.nextFloat();
                System.out.print("Enter the breadth of the Rectangle:\n");
                Float breadth = sc.nextFloat();
                shape = new Rectangle(length, breadth);
                break;

            case 3:
                System.out.print("Enter the side of the Square:\n");
                Float side = sc.nextFloat();
                shape = new Square(side);
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        Double perimeter = shape.calculatePerimeter();
        System.out.printf("The perimeter is %.2f", perimeter);

        sc.close();
    }
}
