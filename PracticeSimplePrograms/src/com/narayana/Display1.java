package com.narayana;

class Event {
    public void perform() {
        System.out.println("A general event is being performed.");
    }
}

class MusicShow extends Event {
    @Override
    public void perform() {
        System.out.println("A music show is being performed with live instruments.");
    }
}

class MagicShow extends Event {
    @Override
    public void perform() {
        System.out.println("A magic show is being performed with amazing tricks.");
    }
}

class DramaShow extends Event {
    @Override
    public void perform() {
        System.out.println("A drama show is being performed by theater artists.");
    }
}

public class Display1 {
    public static void main(String[] args) {
        Event e; 

        e = new MusicShow();
        e.perform();         

        e = new MagicShow(); 
        e.perform();         

        e = new DramaShow();
        e.perform();       
    }
}
