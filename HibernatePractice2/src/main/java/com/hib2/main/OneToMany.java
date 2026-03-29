package com.hib2.main;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import entity.Project;
import entity.Student;
import entity.StudentDetails;
import entity.Subject;

public class OneToMany {
	public static void main(String[] args) {
		Session session=new Configuration().configure()
				.addAnnotatedClass(StudentDetails.class)
				.addAnnotatedClass(Student.class)
				.addAnnotatedClass(Subject.class)
				.addAnnotatedClass(Project.class)
				.buildSessionFactory().openSession();
		Transaction transaction=session.beginTransaction();
		
		
		
		
//		StudentDetails studentDetails = new StudentDetails("HYD", "9876544567");
//		Student student = new Student("hari", "hari@gmail.com",studentDetails);
//		
//		
//		
//		Subject sub1 = new Subject("TEL", 19,student);
//		Subject sub2 = new Subject("HIN", 18,student);
//		Subject sub3 = new Subject("ENG", 15,student);
//		Subject sub4 = new Subject("MATHS", 22,student);
		
		
		
//		List<Subject> subList1 = new ArrayList<Subject>();
//		subList1.add(sub1);
//		subList1.add(sub3);
//		subList1.add(sub4);
//		
//		List<Subject> subList2 = new ArrayList<Subject>();
//		subList2.add(sub2);
//		subList2.add(sub3);
//		subList2.add(sub4);
//		
//		//one to one bi-directional
//		student.setStudentDetails(studentDetails);
//		studentDetails.setStudent(student);
//		
//		//one to many bi-directional
//		student.setSubjectList(subList1);
//		sub1.setStudent(student);
//		sub3.setStudent(student);
//		sub4.setStudent(student);
//		session.save(sub1);
//		session.save(sub2);
		
		
		//fetching
		Student student = session.get(Student.class, 11);
		System.out.println(student.getStudentDetails());
		
		List<Subject> list = student.getSubjectList();
		
		for (Subject subject : list) {
			System.out.println(subject);
		}
		
		transaction.commit();
	}
}
