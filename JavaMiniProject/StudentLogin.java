package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class StudentLogin {

	static String username;
	static String password;
    public static final String sql = "select *from students where username = ? and passwords = ?";
    
	public static void CheckLogin() {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the username :- ");
		username = sc.nextLine();
		System.out.println("Enter the password :- ");
	    password = sc.nextLine();
	    
	    try {
	    
	    	  Connection con = ConnectionTest.getConnectionDetails();
	    	  PreparedStatement pre = con.prepareStatement(sql);
	    	  pre.setString(1,username);
	    	  pre.setString(2,password);
	    	  
	    	  ResultSet rs = pre.executeQuery();
	    	  
	    	  if(rs.next()) {
	    		  
	    		  System.out.println("Login is successfull, Welcome...!"  +  rs.getString("username"));
	    		  System.out.println();
	    		  AfterLoginSelection.getLoginSelection();
	    	
	    	  }
	    	  
	    	  else {
	    		  
	    		  System.out.println("Invalid you have to enter the correct username and passsword...!");
	    	  }
	    	   
	    	  System.out.println();
	    	  
	    }catch(Exception e ) {
	    	
	    	e.printStackTrace();
	    }
	}
	
	public static void main(String[] args) {
		
		CheckLogin();
		
		
		
		
	}
}
