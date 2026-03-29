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

public class OneToOne {

	public static void main(String[] args) {
		System.out.println("HELLos");
		Session session=new Configuration().configure()
				.addAnnotatedClass(StudentDetails.class)
				.addAnnotatedClass(Student.class)
				.addAnnotatedClass(Project.class)
				.addAnnotatedClass(Subject.class)
				.buildSessionFactory().openSession();
		Transaction transaction=session.beginTransaction();
		
		
		
		Student student = new Student("rahul", "rahul@gmail.com");
		StudentDetails studentDetails = new StudentDetails("HYD", "9876544567");
		
		//create 
//		student.setStudentDetails(studentDetails);
//		studentDetails.setStudent(student);
//		session.save(studentDetails);
		
		
		//fetch
		Query q = session.createQuery("From Student");
		
		List<Student> list = q.list();
		
		for (Student object : list) {
			System.out.println(object);
			System.err.println(object.getStudentDetails());
		}
		
		
		//delete
//		Student stu = session.get(Student.class, 6);
//		System.out.println(stu);
//		session.delete(stu);
		
		
		transaction.commit();
	}
}
