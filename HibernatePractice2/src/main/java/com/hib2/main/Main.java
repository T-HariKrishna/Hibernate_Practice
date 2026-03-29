package com.hib2.main;


import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import entity.Project;
import entity.Student;
import entity.StudentDetails;
import entity.Subject;

public class Main {
	public static void main(String[] args) {
		
		
		
		System.out.println("HELLO");
		
		Session session=new Configuration().configure().addAnnotatedClass(Student.class)
				.addAnnotatedClass(Subject.class)
		        .addAnnotatedClass(Project.class).addAnnotatedClass(StudentDetails.class)
				.buildSessionFactory().openSession();
		Transaction transaction=session.beginTransaction();
		
		
		
		
		Query query = session.createQuery("FROM Student");
		List resultList = query.getResultList();
		
		for (Object object : resultList) {
			System.out.println(object);
		}
		
		
		transaction.commit();
//		Student student = new Student("hari", "hari@gmail.com");
//		session.save(student);
		
		
	}
}
