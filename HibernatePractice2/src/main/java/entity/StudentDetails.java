package entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name = "StudentDetails")
public class StudentDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "studentDetailsId")
	private int studentDetailsId;
	
	@Column(name = "city")
	private String city;
	@Column(name = "phone")
	private String phone;
	
	
	//to make it Bi-directional mappedBy value is same as joinColumn field/variable value
	@OneToOne(mappedBy = "studentDetails" ,cascade = CascadeType.ALL)
	private Student student;
	
	

	public StudentDetails() {
		// TODO Auto-generated constructor stub
	}
	
	
	
	public StudentDetails(int studentDetailsId, String city, String phone, Student student) {
		super();
		this.studentDetailsId = studentDetailsId;
		this.city = city;
		this.phone = phone;
		this.student = student;
	}



	public StudentDetails(int studentDetailsId, String city, String phone) {
		super();
		this.studentDetailsId = studentDetailsId;
		this.city = city;
		this.phone = phone;
	}
	public StudentDetails(String city, String phone) {
		super();
		this.city = city;
		this.phone = phone;
	}

	
	public Student getStudent() {
		return student;
	}

	public void setStudent(Student student) {
		this.student = student;
	}
	
	
	public int getStudentDetailsId() {
		return studentDetailsId;
	}

	public void setStudentDetailsId(int studentDetailsId) {
		this.studentDetailsId = studentDetailsId;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return studentDetailsId + " " + city + " " + phone  ;
	}
	
	
}
