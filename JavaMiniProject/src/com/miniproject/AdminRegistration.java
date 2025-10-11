package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AdminRegistration {

	
	
	static Scanner sc = null;
	
	private static boolean checkUserAvailability(String username , String email ,String mobNum) {
		
		
		try {
			Connection con = ConnectionTest.getConnectionDetails();
			
			PreparedStatement pre  = con.prepareStatement("select * from admin where username = ?");
			pre.setString(1, username);
			
			PreparedStatement pre2 = con.prepareStatement("select * from admin where email = ?");
			pre2.setString(1, email);
		
			PreparedStatement pre3 = con.prepareStatement("select * from admin where mobile_number = ?");
			pre3.setString(1, mobNum); 
			
			ResultSet rs = pre.executeQuery();
			ResultSet rs2 =pre2.executeQuery();
			ResultSet rs3 =pre3.executeQuery();
			if(rs.next()) {
				System.out.println("Username is already taken...Try  another Username");
				return false;
				
				
			}else if(rs2.next()) {
				System.out.println("E-mail is already registered with another ID....");
				return false ;
			}else if(rs3.next()){
				System.out.println("Mobile_Number is already registered with another ID....");
				return false;
				
			}
			
			
		} catch (SQLException e) {
			
			System.out.println(e.getMessage());
		}
		
		return true;
		
	}
	
	
	
	
	private static void getSaveAdmin(String firstname ,String lastname,String username ,String password,String city,String email,String mobNum ) {
		 
	
		try {
			Connection con = ConnectionTest.getConnectionDetails();
			
			PreparedStatement pre =con.prepareStatement
			("insert into admin (first_name,last_name,username,password,city,email,mobile_number)values(?,?,?,?,?,?,?)");
			
			pre.setString(1,firstname);
			pre.setString(2,lastname);
			pre.setString(3,username);
			pre.setString(4,password);
			pre.setString(5,city);
			pre.setString(6,email);
			pre.setString(7,mobNum);
			
			pre.executeUpdate();
			System.out.println("{------REGISTRATION SUCCESSFULL------(^-^) }");
		
			
			
		}catch(SQLException s) {
			System.out.println(s.getMessage());
			
		}finally {
			sc.close();
		}
		
		
	}
	
	public static String getRegister() {
		sc  = new Scanner(System.in);
		System.out.println("Enter the First_Name : ");
		String firstName = sc.nextLine();
		if(!firstName.matches("[a-zA-Z]+")) {
		    System.out.println("Invalid First Name! Please enter only alphabets.");
		    return"";
		}
		
		System.out.println("Enter the Last_Name :  ");
		String lastName = sc.nextLine();
		if(!lastName.matches("[a-zA-Z]+")) {
		    System.out.println("Invalid Last Name! Please enter only alphabets.");
		    return "" ;
		} 
		System.out.println("Enter the Username : ");
		String username = sc.nextLine();
		if(!username.contains("@") && !username.contains("$") ) {
			System.out.println("Use the special symbol '@' or '$' in Username... ");
			return "";
			
		}
		System.out.println("Enter the Password : ");
		String password = sc.nextLine();
		 if(password.length() < 8) {
			System.out.println("Password should be of 8 characters...");
			return "";
		}
		 
		System.out.println("Enter the City : ");
		String city = sc.nextLine();
		
		System.out.println("Enter the E-mail : ");
		String email =sc.nextLine();
		 if(!email.contains("@") || !email.contains(".")) {
			System.out.println("Invalid E-mail");
			return "" ;
		}
		 
		System.out.println("Enter the Mobile_Number : ");
		String mobNum = sc.nextLine();
		 if(mobNum.length() != 10) {
			System.out.println("Mobile_Number should have 10 digits...");
			return "" ;
		}
		
		System.out.println("Enter the Pass Key : ");
		String passkey = sc.nextLine();
		String pass = "GroupA2025";
		
	if(passkey.equals(pass)) {
		
		
		if(checkUserAvailability(username, email, mobNum) == true) {
		getSaveAdmin(firstName, lastName, username, password, city, email, mobNum);
		}
		return"";
	}else {
		System.out.println("PASS KEY DOESN'T MATCH....YOU CAN'T REGISTER :( ");
	}
		
	return "";
	}
	public static void main(String[] args) {
		getRegister();
	}



}
