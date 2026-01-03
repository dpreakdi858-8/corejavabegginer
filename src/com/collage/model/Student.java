package com.collage.model;

public class Student extends Person{
	
	private int studentId;
	private String department;
	private String courseName;
	
	public  Student() {
		
	}
	
	public  Student (int studentId, String department, String courseName) {
		this.studentId=studentId;
		this.department=department;
		this.courseName=courseName;
	}
     /// getter and setter methods
	public int getstudentId() {
		return studentId;
	}

	public void setstudentId(int studentId) {
		this.studentId = studentId;
	}

	public String getdepartment() {
		return department;
	}

	public void setdepartment(String department) {
		this.department = department;
	}

	public String getcourseName() {
		return courseName;
	}

	public void setcourseName(String courseName) {
		this.courseName = courseName;
	}
	
	public void displaystudentDetails() {
		 System.out.println("Name: " + getname());
		 System.out.println("Age : " +getage());
		 System.out.println("ContactNumber :"+ getcontactNumber());
		System.out.println("StudentId is :"+studentId);
		System.out.println("Department is :"+department);
		System.out.println("CourseName is :"+courseName);
		
	}
	

}
