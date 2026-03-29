package entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="subject")
public class Subject {
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="subjectId")
	private int subjectId;
	
	@Column(name = "subjectName")
	private String subjectName;
	
	@Column(name = "noOfHours")
	private int  noOfHours;

	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "studentId")
	private Student student;
	
	 public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}

	public Subject() {
		// TODO Auto-generated constructor stub
	}
	 
	
	
	public Subject( String subjectName, int noOfHours, Student student) {
		super();
		this.subjectName = subjectName;
		this.noOfHours = noOfHours;
		this.student = student;
	}

	public Subject(int subjectId, String subjectName, int noOfHours) {
		super();
		this.subjectId = subjectId;
		this.subjectName = subjectName;
		this.noOfHours = noOfHours;
	}

	public Subject(String subjectName, int noOfHours) {
		super();
		this.subjectName = subjectName;
		this.noOfHours = noOfHours;
	}

	public int getSubjectId() {
		return subjectId;
	}

	public void setSubjectId(int subjectId) {
		this.subjectId = subjectId;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public int getNoOfHours() {
		return noOfHours;
	}

	public void setNoOfHours(int noOfHours) {
		this.noOfHours = noOfHours;
	}

	@Override
	public String toString() {
		return subjectId + "  " + subjectName + "  " + noOfHours  ;
	}

	
	
	
}
