package com.hibernate;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class Main {
    public static void main(String[] args){
        Alien al = new Alien();
        al.setAid(107);
        al.setAname("Ahmed");
        al.setTech("Spring");

//        Configuration config = new Configuration();
//        config.addAnnotatedClass(com.hibernate.Alien.class);
//        config.configure();
//        SessionFactory factory = config.buildSessionFactory();
        SessionFactory factory = new Configuration().addAnnotatedClass(com.hibernate.Alien.class).configure().buildSessionFactory();

        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        session.persist(al);
        transaction.commit();
        factory.close();
    }
}
