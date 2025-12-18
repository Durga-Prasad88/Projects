package com.onetomany;

import java.util.ArrayList;

class EventTypeBO {
    public void display(ArrayList<EventType> list) {
        for (EventType et : list) {
            System.out.println("Event Type:" + et.getName());
            System.out.printf("%-20s%-20s%-20s\n", "Name", "Detail", "Organiser Name");

            for (Event e : et.getList()) {
                System.out.printf("%-20s%-20s%-20s\n",
                        e.getName(),
                        e.getDetail(),
                        e.getOrganiserName());
            }
        }
    }
}