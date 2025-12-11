package com.kodnest.ThirdHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {
    public static void main(String[] args) {
    	Scanner sc = new Scanner (System.in);
        //Hibernate steps-->
    	//s1,2
    	SessionFactory factory= new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	//Step3
    	Session session = factory.openSession();
    	//step4
    	Transaction transaction = session.beginTransaction();
    	//step5
    	//check whether data is present DB if present then delete
    	System.out.println("Enter student id to delete: ");
    	int id = sc.nextInt();
    	Student obj = session.get(Student.class,id);
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Student deleted Successfully");
    	}
    	else {
    		System.out.println("Student does not exist");
    	}
    	transaction.commit();
    	session.close();
    	factory.close();
    }
}
