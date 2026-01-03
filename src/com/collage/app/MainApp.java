package com.collage.app;

 import java.util.Scanner;
 
import com.collage.model.Student;
import com.collage.service.StudentService;

public class MainApp {
	public static void main (String [] args) {
		
	
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter  name :");
	String name=sc.next();
	System.out.println("Enter  age:");
	int age=sc.nextInt();
	System.out.println("Enter your contactNumber :");
	long contactNumber=sc.nextLong();
	System.out.println("Enter  studentId :");
	int studentId=sc.nextInt();
	System.out.println("Enter deparment name :");
	String department=sc.next();
	System.out.println("Enter course Name :");
	String courseName=sc.next();
	
//	System.out.println("Enter courseCode :");
//	int coursecode=sc.nextInt();
	
//	System.out.println("Enter CourseTitle");
//	String courseTitle=sc.next();
	System.out.println("Enter CourseFee");
	double courseFee=sc.nextDouble();
	

	
	
	
	
	
	
    Student student = new Student(studentId, department, courseName);
    student.setname(name);
    student.setage(age);

    student.setcontactNumber(contactNumber);

    StudentService service = new StudentService();
    double discount = service.calculateDiscountedFee(department, courseFee);
    double finalFee = courseFee - discount;

    student.displaystudentDetails();
    System.out.println("Original Fee: " + courseFee);
    System.out.println("Discount Applied: " + (courseFee - finalFee));
    System.out.println("Final Payable Fee: " + finalFee);

    sc.close();
}
}
