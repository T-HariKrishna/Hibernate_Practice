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

public class ManyToMany {

	public static void main(String[] args) {
		Session session=new Configuration().configure()
				.addAnnotatedClass(StudentDetails.class)
				.addAnnotatedClass(Student.class)
				.addAnnotatedClass(Subject.class)
				.addAnnotatedClass(Project.class)
				.buildSessionFactory().openSession();
		Transaction transaction=session.beginTransaction();
		
		
		
		Student student = new Student("krishna", "krishna@gmail.com");
		
		StudentDetails studentDetails = new StudentDetails("HYD", "9876544567");
		
		
		Subject sub1 = new Subject("TEL", 19);
		Subject sub2 = new Subject("HIN", 18);
		Subject sub3 = new Subject("ENG", 15);
		Subject sub4 = new Subject("MATHS", 22);
		
		List<Subject> subList1 = new ArrayList<Subject>();
		subList1.add(sub1);
		subList1.add(sub3);
		subList1.add(sub4);
		
		List<Subject> subList2 = new ArrayList<Subject>();
		subList2.add(sub2);
		subList2.add(sub3);
		subList2.add(sub4);
		
		
		List<Project> projectList = new ArrayList<Project>();
		Project project1 = new Project("Front-end", 4);
		Project project2 = new Project("Back-end", 5);
		Project project3 = new Project("Full-stack", 12);
		
		projectList.add(project1);
		projectList.add(project2);
		
		
		//one to one bi-directional
		//1
		student.setStudentDetails(studentDetails);
		studentDetails.setStudent(student);
		
		//one to many bi-directional
		//2
		student.setSubjectList(subList1);
		sub1.setStudent(student);
		sub3.setStudent(student);
		sub4.setStudent(student);
		
		//3.many to many 
		student.setProjectList(projectList);
		
		
		
		session.save(student);
		transaction.commit();
	}
}
