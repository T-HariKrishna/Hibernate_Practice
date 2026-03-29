package entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "student")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "studentId")
	private int studentId;
	
	@Column(name="name")
	private String name;
	
	@Column(name="gmail")
	private String gmail;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "studentDetailsId")
	private StudentDetails studentDetails;
	
	
	//in subject class/table/entity student info column to be created, not in this (student) class b/c student will be one, subjects will many 
	@OneToMany(mappedBy = "student",cascade = CascadeType.ALL)
	//the mappedBy value is the variable name of manyToOne column  from the Subject class
	private List<Subject> subjectList;
	
	
	//many to many
	@ManyToMany(cascade = CascadeType.ALL)
	@JoinTable(name = "student_project",joinColumns = {@JoinColumn(name="studentId")},
	inverseJoinColumns = {@JoinColumn(name="projectId")})
	private List<Project> projectList;
	
	
	public List<Project> getProjectList() {
		return projectList;
	}

	public void setProjectList(List<Project> projectList) {
		this.projectList = projectList;
	}

	public List<Subject> getSubjectList() {
		return subjectList;
	}

	public void setSubjectList(List<Subject> subjectList) {
		this.subjectList = subjectList;
	}

	public StudentDetails getStudentDetails() {
		return studentDetails;
	}

	public void setStudentDetails(StudentDetails studentDetails) {
		this.studentDetails = studentDetails;
	}

	public Student() {
		// TODO Auto-generated constructor stub
	}
	
	public Student(String name, String gmail) {
		super();
		this.name = name;
		this.gmail = gmail;
	}
	
	
	public Student(int studentId, String name, String gmail) {
		super();
		this.studentId = studentId;
		this.name = name;
		this.gmail = gmail;
	}
	
	
	
	
	public Student(String name, String gmail, StudentDetails studentDetails) {
		super();
		this.name = name;
		this.gmail = gmail;
		this.studentDetails = studentDetails;
	}

	

	public int getStudentId() {
		return studentId;
	}
	public void setStudentId(int studentId) {
		this.studentId = studentId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGmail() {
		return gmail;
	}
	public void setGmail(String gmail) {
		this.gmail = gmail;
	}
	@Override
	public String toString() {
		return studentId + "  " + name + "  " + gmail+" "+ studentDetails +" "+projectList;
	}
	
	
	
}
