package com.giet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		
	    Configuration cfg= new Configuration();
	    
	    cfg.configure("NewFile.xml");
	    
	    cfg.addAnnotatedClass(com.giet.Student.class);
	    
	    SessionFactory factory=cfg.buildSessionFactory();
	    Session session = factory.openSession();
	    Transaction tx=session.beginTransaction();
	    Student s= new Student(1,"nagesh",45);
	    session.persist(s);
	    tx.commit();
	    

	}

}
