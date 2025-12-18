package com.booking;
import java.util.*;
import java.text.*;

public class ExportBooking implements Export {

    @Override
    public String exportJSON(List<TicketBooking> bookings) {
        StringBuilder json = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        json.append("[\n");
        for (int i = 0; i < bookings.size(); i++) {
            TicketBooking tb = bookings.get(i);
            json.append("{\n");
            json.append("\"customer\" : \"" + tb.getCustomer() + "\",\n");
            json.append("\"price\" : " + tb.getPrice() + ",\n");
            json.append("\"bookingTime\" : \"" + sdf.format(tb.getBookingTime()) + "\",\n");
            json.append("\"stageEventShow\" : \"" + tb.getStageEventShow() + "\"\n");
            json.append("}");
            if (i < bookings.size() - 1) {
                json.append(",\n");
            } else {
                json.append("\n");
            }
        }
        json.append("]");
        return json.toString();
    }

    @Override
    public String exportCSV(List<TicketBooking> bookings) {
        StringBuilder csv = new StringBuilder();
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        csv.append("customer,price,bookingTime,stageEventShow\n");
        for (TicketBooking tb : bookings) {
            csv.append(tb.getCustomer() + "," + tb.getPrice() + "," +
                       sdf.format(tb.getBookingTime()) + "," +
                       tb.getStageEventShow() + "\n");
        }
        return csv.toString().trim();
    }
}
