package com.klu.HibernateHCQL;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.criterion.Restrictions;

import com.klu.HibernateHCQL.model.Student;

public class HcqlDemo {
	
	public static void main(String[] ars) {
		
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		SessionFactory sf = cfg.buildSessionFactory();
		Session session=sf.openSession();
		Transaction tx=session.beginTransaction();
		
		Student s=new Student();
		s.setSrollno(1);
		s.setSname("Lasya");
		s.setSemfee(20000);
		session.persist(s);
		
		Student s1=new Student();
		s1.setSrollno(2);
		s1.setSname("Vanaja");
		s1.setSemfee(30000);
		session.persist(s1);
		
		Student s2=new Student();
		s2.setSrollno(3);
		s2.setSname("Subash");
		s2.setSemfee(20000);
		session.persist(s2);
		
		
		Criteria c = session.createCriteria(Student.class);
		//c.add(Restrictions.gt("semfee", 30000.0));
		//c.add(Restrictions.eq("sname","Deepthi"));
		c.add(Restrictions.gt("Semfee",30000.0));
		
		List<Student> list = c.list();
		
		
		for(Student stu : list) {
			System.out.println(
				stu.getSrollno() + " "+
				stu.getSname() + " " +
				stu.getSemfee()
				);
		}
		
		    tx.commit();
	        session.close();
	        sf.close();
	        System.out.println("table created and data inserted");

}
}
