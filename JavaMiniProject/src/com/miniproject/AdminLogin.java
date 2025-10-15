package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AdminLogin {

	
	  static Scanner sc = null;
	
 private static boolean getLogin(String username , String password) throws SQLException {
	  
	   Connection con = null;
	   PreparedStatement pre = null;
	   
	  try {
	
		  
		con =   ConnectionTest.getConnectionDetails();
		
	    pre = con.prepareStatement("select * from admin where username=? and password = ?");
		
		pre.setString(1, username);
		pre.setString(2, password);
		
		ResultSet rs = pre.executeQuery();
		
		if(rs.next()) {
			return true;
		}
			
	} catch (SQLException e) {
		
		e.printStackTrace();
	}finally {
		
		con.close();
		pre.close();
	}
	  return false;
}

public static void checkLogin() throws SQLException {
	  
	      sc = new Scanner(System.in);
	   do {   
	     System.out.println("[-----ADMIN_LOGIN-----]");
	  System.out.println("Enter the Username : ");
	  String  username  = sc.nextLine();
	  System.out.println("Enter the Password : ");
	  String password = sc.nextLine();
	  
	  
	  
	  if(getLogin(username,password)== true) {
		  System.out.println("LOGIN SUCEESSFUL....WELCOME :) "+username);
		  System.out.println();
		  AfterAdminLogin.getSelection();
		  break;
	  }else {
		  System.out.println("LOGIN REGECTED...CHECK CREDENTIALS ");
		  System.out.println("");
	  }
	   }while(retryAdminLogin())  ;
	  
	  
}
private static boolean retryAdminLogin() {
	 sc = new Scanner(System.in);
		while(true) {
			System.out.println("Retry Login (Yes/No)");
			String ans = sc.nextLine();
			System.out.println("");
			
			if(ans.equalsIgnoreCase("Yes")) {
				return true;
			}else if(ans.equalsIgnoreCase("No")) {
				return false;
			}else {
				System.out.println(" Invalid input! Please enter Yes or No. ");
			}
			
		}
	
	
}
public static void main(String[] args) throws SQLException {
	
	checkLogin();
	
}




}
