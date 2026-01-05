package com.klu;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    // static SessionFactory object
    private static SessionFactory factory;

    // static block
    static {
        try {
            factory = new Configuration()
                        .configure()
                        .buildSessionFactory();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // getter method
    public static SessionFactory getSessionFactory() {
        return factory;
    }

    // main method (for testing only)
    public static void main(String[] args) {
        SessionFactory sf = HibernateUtil.getSessionFactory();

        if (sf != null) {
            System.out.println("SessionFactory created successfully");
        } else {
            System.out.println("SessionFactory creation failed");
        }
    }
}
