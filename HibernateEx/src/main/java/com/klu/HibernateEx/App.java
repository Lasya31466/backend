package com.klu.HibernateEx;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.HibernateEx.model.Product;

public class App {
    public static void main(String[] args) {

        System.out.println("Hello World!");

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Product p = new Product();
        p.setPid(1);
        p.setPname("Mobile");
        p.setPrice(2000);

        session.save(p);   // IMPORTANT
        tx.commit();

        session.close();
        sf.close();

        System.out.println("Table created and data inserted");
    }
}
