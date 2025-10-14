package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class AdminRegistration {
	
	
	static String username ;
   static String email;
   static String mobNum;
	
	static Scanner sc = null;
	
	private static boolean  checkUserAvailability() {
		
		 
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
				System.out.println("Username is already taken...try another");
				do {
				System.out.println("Re-Enter the UserName..");
				 username = sc.nextLine();
				if(checkUserAvailability()==true) {
					return true;
					
				}
				
				}while(true);
				
			
			
				
				
			}else if(rs2.next()) {
				System.out.println("Email is already register..");
				do {
					System.out.println("Re-Enter the E-mail : ");
					email = sc.nextLine();
					 if(!email.contains("@") || !email.contains(".")) {
						 System.out.println("Invalid Email");
						 do {
							 System.out.println("Re-Enter the Email");
							 email =sc.nextLine();
							 if(email.contains("@")&& email.contains(".")) {
								 break;
							 }
							 
							 
						 }while(true);
					 }				
					  if(checkUserAvailability()==true) {
						return true;
					}
				}while(true);
				
				
			}else if(rs3.next()){
				System.out.println("Mobile_Number is already register..");
				do {
					System.out.println("Re-Emter the Mobile_Number : ");
					mobNum = sc.nextLine();
					if(mobNum.length()!=10) {
						System.out.println("Mobile_Number Should have 10 digits..");
						do {
							System.out.println("Re-Enter the Mobile_Number : ");
							mobNum = sc.nextLine();
							if(mobNum.length()==10) {
								break;
							}
						}while(true);
					}
					if(checkUserAvailability() == true) {
						return true;
					}
				}while(true);
				
				
				
				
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
			
		}
//		finally {
//			sc.close();
//		}
		
		
	}
	
	public static void getRegister() {
		sc  = new Scanner(System.in);
		System.out.println("[-----ADMIN_REGISTRATION FORM-----]");
		System.out.println("");
		System.out.println("Enter the First_Name : ");
		String first = sc.nextLine();
		String first_name = first.substring(0, 1).toUpperCase()+ first.substring(1).toLowerCase();
		if(!first_name.matches("[a-zA-Z]+")) {
		    System.out.println("Invalid First Name! Please enter only alphabets.");
		   
		    do {
		    System.out.println("Re-Enter the First_Name : ");
		    String refristName = sc.nextLine();
		    if(refristName.matches("[a-zA-Z]+")) {
		    	first=refristName;
		    	break;
		    }
		    }while(true);
		    
		   
		   
		}
		
		System.out.println("Enter the Last_Name :  ");
		String last = sc.nextLine();
		String last_name = last.substring(0, 1).toUpperCase()+ last.substring(1).toLowerCase();
		if(!last_name.matches("[a-zA-Z]+")) {
		    System.out.println("Invalid Last Name! Please enter only alphabets.");
		    
		    do {
			    System.out.println("Re-Enter the Last_Name : ");
			    String relastName = sc.nextLine();
			    if(relastName.matches("[a-zA-Z]+")) {
			    	last=relastName;
			    	break;
			    }
			    }while(true);
		   
		   
		} 
		
		System.out.println("Enter the Username : ");
		username = sc.nextLine();
		
		System.out.println("Enter the Password : ");
		String password = sc.nextLine();
		 if(password.length() < 8) {
			System.out.println("Password should be of 8 characters...");
			
			do {
			 System.out.println("Re-Enter the password : ");
			    String repass = sc.nextLine();
			    if(password.length()>=8) {
			    	password = repass;
			    	break;
			    }
			    
			}while(true);
		}
		 
		System.out.println("Enter the City : ");
		String city = sc.nextLine();
		String City = city.substring(0, 1).toUpperCase()+city.substring(1).toLowerCase();
		if(!City.matches("[a-zA-Z]+")) {
		    System.out.println("Invalid City ! Please enter only alphabets.");
		    do {
		    System.out.println("Re-Enter the City : ");
		    String recity = sc.nextLine();
		    if(recity.matches("[a-zA-Z]+")) {
		    	city = recity;
		    	break;
		    }
		    }while(true);
		    
		   
		} 
		
		System.out.println("Enter the E-mail : ");
		 email =sc.nextLine();
		 if(!email.contains("@") || !email.contains(".")) {
			System.out.println("Invalid E-mail");
			
			do {
			 System.out.println("Re-Enter the E-mail : ");
			    String reemail = sc.nextLine();
			    if(reemail.contains("@")&& reemail.contains(".")) {
			    	email=reemail;
			    	break;
			    }
			}while(true);
		
		}
		 
		System.out.println("Enter the Mobile_Number : ");
		 mobNum = sc.nextLine();
		 if (mobNum.matches("[a-zA-Z]+") || mobNum.length() != 10 ) {
			 if(mobNum.matches("[a-zA-Z]+") ) {
			System.out.println("Mobile_Number should have only digits...");
			do {
				System.out.println("Re-Enter the Mobile_Number :");
				String remobile = sc.nextLine();
				if(!remobile.matches("[a-zA-Z]+")) {
					mobNum = remobile;
					break;
				}
			}while(true);
			} if(mobNum.length() != 10 ) {
				System.out.println("Mobile_Number should have 10 digits...");
				do {
				 System.out.println("Re-Enter the Mobile_Number : ");
				    String remobile = sc.nextLine();
				    if(remobile.length() ==10) {
				    	mobNum=remobile;
				    	break;
				    }
				}while(true);
				
			}
			
		} 
		
		System.out.println("Enter the Pass Key : ");
		String passkey = sc.nextLine();
		String pass = "GroupA2025";
		
		System.out.println("");
		
	if(passkey.equals(pass)) {
		
		  if(checkUserAvailability() == true) {
			  getSaveAdmin(first_name, last_name, username, password, City, email, mobNum);
		  }
		
		
	}else {
		System.out.println("PASS KEY DOESN'T MATCH....YOU CAN'T REGISTER :( ");
	}
		
	
	}
	public static void main(String[] args) {
		getRegister();
	}



}
