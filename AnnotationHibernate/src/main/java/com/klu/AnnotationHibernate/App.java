package com.klu.AnnotationHibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.klu.AnnotationHibernate.model.Employee;
/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();
        
        
        Employee e =new Employee();
        e.setName("lasya");
        e.setSalary(20000);
        session.persist(e);
        
        Employee e1 =new Employee();
        e1.setName("vasavi");
        e1.setSalary(30000);
        session.persist(e1);
        
        
        tx.commit();
        session.close();
        
        //select Operation
        
     // SELECT
        session = sf.openSession();
        List<Employee> list =
                session.createQuery("from Employee", Employee.class).list();

        System.out.println("---- Employee Table ----");
        for (Employee e2 : list) {
            System.out.println(
                    e2.getId() + " " +
                    e2.getName() + " " +
                    e2.getSalary()
            );
        }
        session.close();

        // UPDATE
        session = sf.openSession();
        tx = session.beginTransaction();
        Employee emp = session.find(Employee.class, 1);
        emp.setSalary(50000);
        tx.commit();
        session.close();

        // DELETE
        session = sf.openSession();
        tx = session.beginTransaction();
        Employee del = session.find(Employee.class, 2);
        session.remove(del);
        tx.commit();
        session.close();

        sf.close();
    }
    
}



     