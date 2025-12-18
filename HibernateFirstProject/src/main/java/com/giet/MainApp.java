package com.giet;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class MainApp {
    public static void main(String[] args) {
        // Load configuration & build SessionFactory
        SessionFactory factory = new Configuration()
        		.configure("hibernate.xml")
        		.buildSessionFactory();

        // Open a session
        Session session = factory.openSession();

//        // Insert a record
        Transaction tx = session.beginTransaction();
        User user1 = new User("alighagi", "aflafh@gmail.com");
        session.persist(user1);
        tx.commit();

        // Fetch all records
        List<User> users = session.createQuery("from User", User.class).list();
        for(User list:users) {
        	System.out.println(list);
        }
        

        // Close session
        session.close();
        factory.close();
    }
}
