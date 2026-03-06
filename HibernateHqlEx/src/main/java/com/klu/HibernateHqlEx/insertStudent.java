package com.klu.HibernateHqlEx;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;

import com.klu.HibernateHqlEx.model.Student;

public class insertStudent {
  
  public static void main(String[] args) {
        
    Configuration cfg = new Configuration();
    cfg.configure("hibernate.cfg.xml");
    SessionFactory sf = cfg.buildSessionFactory();
    Session s = sf.openSession();    
    Transaction tx = s.beginTransaction();
    
//Method 1
        
        Student stu = new Student();
        stu.setSrollno(10);
        stu.setSname("Doe");
        stu.setSemfee(50000);
        
        s.persist(stu);
        
  
        tx.commit();
        s.close();
        sf.close();
        System.out.println("table created and data inserted");
    
    
    
    }

}