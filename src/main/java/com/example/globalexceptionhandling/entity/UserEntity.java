package com.example.globalexceptionhandling.entity;

import java.sql.Date;

import org.hibernate.validator.constraints.UniqueElements;

import com.example.globalexceptionhandling.ValidPassword;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
                              
@Entity
@Table(name="usertable")
public class UserEntity {
	@Id
	@NotNull(message="User id cannot be null")
	
	private String uid;
	@Column
	
	@NotBlank(message="First Name cannot be blank spaces")
	@NotNull(message="First Name cannot be null")
	private String fname;
	private String lname;
	@NotNull(message="DOB cannot be null")
	@Past(message="DOB cannot be future")
	private Date dob;
	@Email(message="Invalid Email")
	private String email;
	@ValidPassword(message="Invalid Password")
	private String password;
	@Positive
	private float salary;
	@Min(value=0,message="Cannot be negative")
	@Max(value=100,message="Cannot be more than 100")
	private int marks;
	@Pattern(regexp="[0-9]{10}",message="Invalid phone number")
	private String phoneno;
	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public Date getDob() {
		return dob;
	}
	public void setDob(Date dob) {
		this.dob = dob;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public float getSalary() {
		return salary;
	}
	public void setSalary(float salary) {
		this.salary = salary;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public String getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(String phoneno) {
		this.phoneno = phoneno;
	}
}
