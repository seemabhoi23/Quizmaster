package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentLogin {

	static String username;
	static String password;
	
    public static final String sql = "select * from students where username = ? and passwords = ?";
	public static void CheckLogin() throws SQLException {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the username :- ");
		username = sc.nextLine();
		System.out.println("Enter the password :- ");
	    password = sc.nextLine();
	    
	    Connection con = null;
	    PreparedStatement pre = null;
	    try {
	    
	    	  con = ConnectionTest.getConnectionDetails();
	    	  pre = con.prepareStatement(sql);
	    	  pre.setString(1,username);
	    	  pre.setString(2,password);
	    	  
	    	  ResultSet rs = pre.executeQuery();
	    	  
	    	  if(rs.next()) {
	    		  
	    		  System.out.println("Login is successfull, Welcome...!" + rs.getString("username"));
	    		  System.out.println();
	    		  AfterLoginSelection.getLoginSelection();
	    	
	    	  }
	    	  
	    	  else {
	    		  
	    		  System.out.println("Invalid you have to enter the correct username and passsword...!");
	    	  }
	    	   
	    }catch(Exception e ) {
	    	
	    	e.printStackTrace();
	    }finally {
			sc.close();
			con.close();
			pre.close();
		}
	}
	
	public static void main(String[] args) throws SQLException {
		
		CheckLogin();
		
		
	}
}
