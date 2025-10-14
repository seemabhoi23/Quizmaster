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
	     System.out.println("[-----ADMIN_LOGIN-----]");
	  System.out.println("Enter the Username : ");
	  String  username  = sc.nextLine();
	  System.out.println("Enter the Password : ");
	  String password = sc.nextLine();
	  
	  
	  
	  if(getLogin(username,password)== true) {
		  System.out.println("LOGIN SUCEESSFUL....WELCOME :) "+username);
		  System.out.println();
		  AfterAdminLogin.getSelection();
	  }else {
		  System.out.println("LOGIN REGECTED...CHECK CREDENTIALS ");
	  }
	  
}
public static void main(String[] args) throws SQLException {
	
	checkLogin();
	
}




}
