package com.collage.service;

public class StudentService {
	
	

	    public double calculateDiscountedFee(String department, double fee) {
	        if (department.equalsIgnoreCase("IT")) {
	            return fee * 0.10; // 10% discount
	        }
	        return 0;
	    }
	}
	   
   

