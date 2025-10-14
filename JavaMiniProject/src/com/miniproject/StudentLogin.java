package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class StudentLogin {
   
	static Scanner sc = null;
	static String username;
	static String password;
	
    public static final String sql = "select * from students where username = ? and passwords = ?";
	public static void CheckLogin() throws SQLException {
		
		sc= new Scanner(System.in);
		do {
		System.out.println("[-----USER_LOGIN-----]");
		System.out.println("");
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
	    	      break;
	    	  }
	    	  
	    	  else {
	    		  
	    		  System.out.println("Invalid you have to enter the correct username and passsword...!");
	    		  System.out.println("");
	    		  
	    	  }
	    
	    }catch(Exception e ) {
	    	
	    	e.printStackTrace();
	    }finally {

			con.close();
			pre.close();
		}
		}while(retryUserLogin());
	}
	private static boolean retryUserLogin() {
		 sc = new Scanner(System.in);
			while(true) {
				System.out.println("Retry Login (Yes/No)");
				String ans = sc.nextLine();
				System.out.println("");
				
				switch (ans) {
				case "Yes":{
					        return  true;
				            }
				case "No" :{
					        return   false;
				}

				default:
					System.out.println(" Invalid input! Please enter Yes or No. ");
				}
				
			}
		
		
	}
	
	public static void main(String[] args) throws SQLException {
		
		CheckLogin();
		
		
	}
}
