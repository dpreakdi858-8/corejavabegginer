package com.collage.model;

public class Person {
	private String name;
	private int age;
	private long contactNumber;
	
	public  Person() {
		
	}
	  // Parameterized constructor (only student fields)
	public  Person(String name, int age, long contactNumber) {
		this.name=name;
		this.age=age;
		this.contactNumber=contactNumber;
	}
	//getter and setter methods
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name = name;
	}
	public int getage() {
		return age;
	}
	public void setage(int age) {
		this.age = age;
	}
	public long getcontactNumber() {
		return contactNumber;
	}
	public void setcontactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}
	
	

}
