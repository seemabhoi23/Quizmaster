package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentRagInfo {

	public static final String sql = ("insert into students(first_name,last_name,username,passwords,city,email,mobile_number) values(?,?,?,?,?,?,?)");
	
	public static void getStudentInfo() {

    // user input...
	Scanner sc = new Scanner(System.in);
	System.out.println("Hii student for entering the Quiz you have to ragister first...!");
	System.out.println("Enter the first name :- ");
	String first_name = sc.nextLine();
	System.out.println("Enter the last name :- ");
	String last_name = sc.nextLine();
	System.out.println("Enter the username :- ");
	String username = sc.nextLine();
	System.out.println("Enter the password :- ");
	String passwords = sc.nextLine();
	System.out.println("Enter the city :- ");
	String city = sc.nextLine();
	System.out.println("Enter your email ID :- ");
	String email = sc.nextLine();
	System.out.println("Enter your mobile number :- ");
	String mobile_number = sc.nextLine();
	
	// here condition for the data validate...
	
	if(!email.contains("@") || !email.contains(".")) {
		
		System.out.println("Email is not correct...!");
		return;
	}
	
	if(passwords.length() <8 ) {
		
		System.out.println("Password must be have 8 characters...!");
		return;
	}
	
	if(mobile_number.length() != 10) {
		
		System.out.println("mobile number must have the 10 disgits...!");
		return;
	}
	
	
	try {
		
	     Connection con = ConnectionTest.getConnectionDetails();
	     PreparedStatement pre = con.prepareStatement(sql);
	     pre.setString(1,first_name);
	     pre.setString(2,last_name);
	     pre.setString(3,username);
	     pre.setString(4,passwords);
	     pre.setString(5,city);
	     pre.setString(6,email);
	     pre.setString(7,mobile_number);
	     
         int result = pre.executeUpdate();
	     System.out.println("Student data is Successfully inserted into the db " + result);
	    
	    }catch(Exception e) {
		
	    	e.printStackTrace();
	}
}
	public static void main(String[] args) {
		
		getStudentInfo();
	}
	
}
