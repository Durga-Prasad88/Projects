package com.onetoone;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the User detail");
        String userInput = sc.nextLine();
        String[] userDetails = userInput.split(",");

        System.out.println("Enter the contact details");
        String contactInput = sc.nextLine();
        String[] contactDetails = contactInput.split(",");

        ContactDetail contactDetail = new ContactDetail(
            contactDetails[0],
            contactDetails[1],
            contactDetails[2],
            contactDetails[3],
            contactDetails[4]
        );

        User user = new User(
            userDetails[0],
            contactDetail,
            userDetails[1],
            userDetails[2]
        );

        System.out.println(user);

        sc.close();
    }
}