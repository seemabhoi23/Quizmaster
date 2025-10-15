package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentRagInfo {
	static Scanner sc = null;
	public static final String sql = ("insert into students(first_name,last_name,username,passwords,city,email,mobile_number) values(?,?,?,?,?,?,?)");
	
	public static void getStudentInfo() throws SQLException {

    // user input...
	 sc = new Scanner(System.in);
	System.out.println("[-----USER_REGISTRATION FORM-----]");
	System.out.println("Hii student for entering the Quiz you have to register first...!");
	System.out.println("");
	System.out.println("Enter the first name :- ");
	String first_name = sc.nextLine();
	String firstName = first_name.substring(0, 1).toUpperCase()+ first_name.substring(1).toLowerCase();
	if(!firstName.matches("[a-zA-Z]+")) {
	    System.out.println("Invalid First Name! Please enter only alphabets.");
	    return;
	}
	
	System.out.println("Enter the last name :- ");
	String last_name = sc.nextLine();
	String lastName = last_name.substring(0, 1).toUpperCase()+ last_name.substring(1).toLowerCase();
	if(!lastName.matches("[a-zA-Z]+")) {
	    System.out.println("Invalid Last Name! Please enter only alphabets.");
	    return;
	} 
	
	System.out.println("Enter the username :- ");
	String username = sc.nextLine();
	
	System.out.println("Enter the password :- ");
	String passwords = sc.nextLine();
    if(passwords.length() <8 ) {
		
		System.out.println("Password must be have 8 characters...!");
		return;
	}
	System.out.println("Enter the city :- ");
	String city = sc.nextLine();
	String City = city.substring(0, 1).toUpperCase()+ city.substring(1).toLowerCase();
	
	if(!City.matches("[a-zA-Z]+")) {
	    System.out.println("Invalid City ! Please enter only alphabets.");
	    return;
	} 
	
	System.out.println("Enter your email ID :- ");
	String email = sc.nextLine();
    if(!email.contains("@") || !email.contains(".")) {
		
		System.out.println("Email is not correct...!");
		return;
	}
   
	System.out.println("Enter your mobile number :- ");
	String mobile_number = sc.nextLine();
	if(mobile_number.length() != 10) {
		
		System.out.println("mobile number must have the 10 digits...!");
		return;
	}
	System.out.println();
	


	
	
	Connection con =null;
	PreparedStatement pre = null;
	PreparedStatement pre2 = null;
	PreparedStatement pre1 = null;
	PreparedStatement pre3 = null;
	
	try {
		
	     con = ConnectionTest.getConnectionDetails();
	     pre1 =  con.prepareStatement("select username from students where username = ? ");
	     pre2  =  con.prepareStatement("select email from students where email = ? ");
	     pre3  =  con.prepareStatement("select mobile_number from students where mobile_number = ? ");
	     pre = con.prepareStatement(sql);
	     pre.setString(1,firstName);
	     pre.setString(2,lastName);
	     pre.setString(3,username);
	     pre.setString(4,passwords);
	     pre.setString(5,City);
	     pre.setString(6,email);
	     pre.setString(7,mobile_number);
	     
	     pre1.setString(1, username);
	     pre2.setString(1,email);
	     pre3.setString(1, mobile_number);
	    ResultSet rs  =pre1.executeQuery();
	   ResultSet rs2=  pre2.executeQuery();
	    ResultSet rs3 = pre3.executeQuery();
	    
	   
	    
	    if(rs.next()) {
	    	System.out.println("username "+username+" isn't avaiable..Try another username");
	    }else if(rs2.next()) {
	    	System.out.println("Email "+email+" isn't avaiable...Try another email");
	    }else if(rs3.next()) {
	    	System.out.println("Mobile Number is alredy registered with another ID...Try another Mobile Number");
	    	System.out.println();
	    }
	    else {
          pre.executeUpdate();
	     System.out.println("{------REGISTRATION SUCCESSFULL------(^-^) }");
	    }
	     System.out.println();
	    
	    }catch(Exception e) {
		
	    	System.out.println(e.getMessage());
	}finally {
		con.close();
		pre.close();
		pre1.close();
		pre2.close();
		pre3.close();
		
	}
}
	public static void main(String[] args) throws SQLException {
		
		getStudentInfo();
	}
	
}
