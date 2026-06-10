package com.ORM;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;




public class Main {
    public static void main(String[] args) throws NullPointerException{

            Student student = new Student();
            student.setSid(3);
            student.setName("Rinzin");
            student.setTech("Rust");
        // first create a configuration
        Configuration config = new Configuration();
        config.addAnnotatedClass(com.ORM.Student.class);
        config.configure("hibernate.cfg.xml");
        // once configured, add the configuration to SessionFactory.
        SessionFactory factory = config.buildSessionFactory();
        // open a new session from SessionFactory.
        Session session = factory.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(student);
        transaction.commit();
        session.close();
        factory.close();
    }
}