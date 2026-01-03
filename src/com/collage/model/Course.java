package com.collage.model;

public class Course {
	private  int coursecode;
	private String courseTitle;
	private double courseFee;
	
  public Course (int coursecode, String courseTitle, double courseFee) {
	  this.coursecode=coursecode;
	  this.courseTitle=courseTitle;
	  this.courseFee=courseFee;
	  
  }
  //getter and setter mothods

  public int getcoursecode() {
	return coursecode;
  }

  public void setcoursecode(int coursecode) {
	this.coursecode = coursecode;
  }

  public String getcourseTitle() {
	return courseTitle;
  }

  public void setcourseTitle(String courseTitle) {
	this.courseTitle = courseTitle;
  }

  public double getcourseFee() {
	return courseFee;
  }

  public void setcourseFee(double courseFee) {
	this.courseFee = courseFee;
  }
  

}
