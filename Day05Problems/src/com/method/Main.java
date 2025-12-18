package com.method;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Booking details");
        String[] details = sc.nextLine().split(",");
        String stageEvent = details[0];
        String customer = details[1];
        int seats = Integer.parseInt(details[2]);

        TicketBooking booking = new TicketBooking(stageEvent, customer, seats);

        System.out.println("Payment mode");
        System.out.println("1.Cash payment");
        System.out.println("2.Wallet payment");
        System.out.println("3.Credit card payment");
        int choice = sc.nextInt();
        sc.nextLine(); 

        switch (choice) {
            case 1:
                System.out.println("Enter the amount");
                double amountCash = sc.nextDouble();
                booking.makePayment(amountCash);
                break;

            case 2:
                System.out.println("Enter the amount");
                double amountWallet = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter the wallet number");
                String walletNo = sc.nextLine();
                booking.makePayment(walletNo, amountWallet);
                break;

            case 3:
                System.out.println("Enter card holder name");
                String holderName = sc.nextLine();
                System.out.println("Enter the amount");
                double amountCard = sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter the credit card type");
                String cardType = sc.nextLine();
                System.out.println("Enter the CCV number");
                String ccv = sc.nextLine();
                booking.makePayment(cardType, ccv, holderName, amountCard);
                break;

            default:
                System.out.println("Invalid choice");
        }

        sc.close();
    }
}