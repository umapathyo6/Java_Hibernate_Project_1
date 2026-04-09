package com.besent._crud_operation;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import com.besent.entity.*;

public class App {
    public static void main(String[] args) {

        // Step 1: Load configuration and create SessionFactory
        Configuration cfg = new Configuration();
        cfg.configure("/com/besent/configure/hibernate.cfg.xml"); // XML file

        SessionFactory factory = cfg.buildSessionFactory();

        // Step 2: Create Session
        Session session = factory.openSession();

        // Step 3: Begin Transaction
        session.beginTransaction();

        // Step 4: Create Object (Entity class)
        User s = new User();
        s.setId(1);
        s.setId(2);
        s.setName("Umapathy");
        s.setCity("Chennai");

        // Step 5: Save Object
        session.save(s);

        // Step 6: Commit Transaction
        session.getTransaction().commit();

        // Step 7: Close Session
        session.close();
        factory.close();

        System.out.println("Data inserted successfully!");
    }
}