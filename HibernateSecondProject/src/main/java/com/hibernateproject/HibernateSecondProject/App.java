package com.hibernateproject.HibernateSecondProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	Scanner sc = new Scanner(System.in);
    	// Hibernate steps
    	
    	SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	
    	Session session = factory.openSession();
    	
    	Transaction tx = session.beginTransaction();
    	
    	System.out.println("Enter the Id:");
    	int id = sc.nextInt();
    	
    	Student obj = session.get(Student.class, id);
    	
    	if (obj != null) {
    		session.remove(obj);
    		System.out.println("Successfully deleted!");
    	} else {
    		System.out.println("Student Id doesn't exist!");
    	}
    	
    	tx.commit();
    	session.close();
    	factory.close();
    }
}
