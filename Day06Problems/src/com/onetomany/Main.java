package com.onetomany;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<EventType> eventTypeList = new ArrayList<>();

        System.out.println("Enter the type of events in CSV format");
        String typeInput = sc.nextLine();
        String[] eventTypes = typeInput.split(",");
        
        for (String typeName : eventTypes) {
            eventTypeList.add(new EventType(typeName.trim(), new ArrayList<Event>()));
        }

        System.out.println("Enter the number of Events");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 1; i <= n; i++) {
            System.out.println("Enter the Event " + i + " Details");
            String eventInput = sc.nextLine();
            String[] eventDetails = eventInput.split(",");

            String name = eventDetails[0];
            String detail = eventDetails[1];
            String type = eventDetails[2];
            String organiserName = eventDetails[3];

            Event event = new Event(name, detail, type, organiserName);
            
            for (EventType et : eventTypeList) {
                if (et.getName().equalsIgnoreCase(type.trim())) {
                    et.getList().add(event);
                }
            }
        }

        EventTypeBO bo = new EventTypeBO();
        bo.display(eventTypeList);

        sc.close();
    }
}
