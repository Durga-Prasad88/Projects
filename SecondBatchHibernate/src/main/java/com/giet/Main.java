package com.giet;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
       Configuration cfg=new Configuration();
		
		cfg.configure("hibernate.xml");
		
		cfg.addAnnotatedClass(com.giet.Employee.class);
		
		SessionFactory factory = cfg.buildSessionFactory();
		
		Session session=factory.openSession();

		Transaction tx= session.beginTransaction();
		
		Employee e= new Employee(39,"giet",20000);

		session.persist(e);
		
		tx.commit();

	}

}
