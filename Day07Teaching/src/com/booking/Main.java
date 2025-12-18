package com.booking;
import java.util.*;
import java.text.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.println("Enter the number of bookings:");
        int n = sc.nextInt();
        sc.nextLine(); 

        List<TicketBooking> bookings = new ArrayList<>();

        System.out.println("Enter the booking details:");
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split("-");
            String customer = parts[0];
            Double price = Double.parseDouble(parts[1]);
            Date bookingTime = sdf.parse(parts[2]);
            String stageEventShow = parts[3];

            bookings.add(new TicketBooking(customer, price, bookingTime, stageEventShow));
        }

        System.out.println("Enter a type:");
        System.out.println("1.JSON");
        System.out.println("2.CSV");
        int type = sc.nextInt();

        ExportBooking exporter = new ExportBooking();

        if (type == 1) {
            System.out.println(exporter.exportJSON(bookings));
        } else if (type == 2) {
            System.out.println(exporter.exportCSV(bookings));
        } else {
            System.out.println("Invalid choice");
        }

        sc.close();
    }
}
