package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        
        SessionFactory sf = cfg.buildSessionFactory();

        
        Session session = sf.openSession();

        
        session.beginTransaction();

        Course c = new Course();
        c.setName("Java");
        c.setDescription("Hibernate Course");
        c.setDate(new Date());
        c.setStatus("Active");

        session.save(c);

        session.getTransaction().commit();

        System.out.println("Record Inserted Successfully!");

        session.beginTransaction();

        Course c1 = session.get(Course.class, c.getId());

        if (c1 != null) {
            System.out.println("\nCourse Found:");
            System.out.println("ID: " + c1.getId());
            System.out.println("Name: " + c1.getName());
            System.out.println("Description: " + c1.getDescription());
            System.out.println("Status: " + c1.getStatus());
        } else {
            System.out.println("Course Not Found!");
        }

        session.getTransaction().commit();

        
        session.close();
        sf.close();
    }
}