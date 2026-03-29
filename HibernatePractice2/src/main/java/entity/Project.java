package entity;

import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "project")
public class Project {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="projectId")
	private int projectId;
	
	@Column(name = "projectName")
	private String projectName;
	
	@Column(name = "noOfStudents")
	private int noOfStudents;
	
	//projectList is the variable name from the Student class
	@ManyToMany(mappedBy = "projectList",cascade = CascadeType.ALL)
	private List<Student> student;
	
	public Project() {
		
	}

	public Project(String projectName, int noOfStudents) {
		super();
		this.projectName = projectName;
		this.noOfStudents = noOfStudents;
	}

	public Project(int projectId, String projectName, int noOfStudents) {
		super();
		this.projectId = projectId;
		this.projectName = projectName;
		this.noOfStudents = noOfStudents;
	}

	public int getProjectId() {
		return projectId;
	}

	public void setProjectId(int projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public int getNoOfStudents() {
		return noOfStudents;
	}

	public void setNoOfStudents(int noOfStudents) {
		this.noOfStudents = noOfStudents;
	}

	@Override
	public String toString() {
		return projectId + "  " + projectName + "  " + noOfStudents;
	}
	
	
	
}
