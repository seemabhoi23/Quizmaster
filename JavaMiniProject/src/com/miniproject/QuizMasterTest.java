package com.miniproject;

import java.sql.SQLException;
import java.util.Scanner;

public class QuizMasterTest {
	

    static Scanner sc = null;
	
	
	public static void get() throws SQLException {
		System.out.println("*_*------WELCOME TO QUIZ MASTER APPLICATION------*_*");
		System.out.println("");
		sc = new Scanner(System.in);
		do {
		System.out.println("Press 1 for getting User Section ");
		System.out.println("Press 2 for getting Admin Section ");
		System.out.println("Press 0 for Exit");
		
		
		
		
		System.out.print("Enter Your Choice >>> ");
		String choice = sc.next();
		
		System.out.println("");
		switch (choice) {
		case "1":{
			    System.out.println("^o^------WELCOME TO QUIZ MASTER USER SECTION------^o^"+"\n");
			    do {
			    System.out.println("Press 1 for User Registration.");
			    System.out.println("Press 2 for Login");
			    System.out.println("Press 0 for Exit");
			    do {
			    System.out.print("Enter Your Choice >>> ");
			    String uChoice = sc.next();
			    System.out.println("");
			    
			 if((uChoice.equals("0") || uChoice.equals("1")||uChoice.equals("2"))  ) {   
			    if(uChoice.equals("1")) {
			    	StudentRagInfo.getStudentInfo();
			    	System.out.println("Press 1 to go  to LOGIN SECTION .");
			    	System.out.println("Press 0 for Exit ");
			    	do {
			    	System.out.println("Enter Your Choice >>>");
			    	String nChoice = sc.next();
			        System.out.println("");
			        
			    	if(nChoice.equals("0")|| nChoice.equals("1")) {
			    	
			    	if(nChoice.equals("1")) {
			    		
			    		StudentLogin.CheckLogin();
			    		
			    	}else if(nChoice.equals("0") ) {

			    		  System.out.print("------THANKYOU FOR VISITING THE QUIZ MASTER'S USER SECTION------- (^-^) ");
			    		
			    	}
			    	break;
			    	}
			    	else {
						System.out.println("! Invalid Choice...Enter Correct Choice ");
						
					}
			    }while(true);
			    	
			    	
			    }
			    else if(uChoice.equals("2")) {
			    	
			    	
			    	StudentLogin.CheckLogin();
			    	
			    }
			    else if(uChoice.equals("0")) {

			  	  System.out.println("------THANKYOU FOR VISITING THE QUIZ MASTER'S USER SECTION------- (^-^) ");
			    }
			    break;
			    }
			    else {
			    	System.out.println("! Invalid Choice...Enter the Choice From above ");
			    }
			
		}while(true);
			   
		}while(getUserPermission());
			    break;
		}
			
		case "2": {
			  System.out.println("^o^-----WELCOME TO QUIZ MASTER ADMIN SECTION-----^o^");
			  System.out.println("");
			  do {
			  System.out.println("Press 1 for Admin Registration.");
			  System.out.println("Press 2 for Login.");
			  System.out.println("Press 0 for Exit.");
			  do {
			  System.out.print("Enter Your Choice >>> ");
			  String aChoice = sc.next();
			  System.out.println("");
			  if(aChoice.equals("1")|| aChoice.equals("2")||aChoice.equals("0")) {
			  if(aChoice.equals("1")) {
				  AdminRegistration.getRegister();
				 do {
				  System.out.println("Press 1 to go to LOGIN SECTION ");
				  System.out.println("Press 0 for exit ");
				  
				  System.out.print("Enter Your Choice >>> ");
				  String iChoice = sc.next();
				  System.out.println("");
				  
				if(iChoice.equals("1")||iChoice.equals("0")) {
				  if(iChoice.equals("1") ) {
					  AdminLogin.checkLogin();
					  
				  }else if(iChoice.equals("0") ) {

					  System.out.print("------THANKYOU FOR VISITING THE QUIZ MASTER'S ADMIN SECTION------- (^-^) ");
					 
					
				  }
				  break;
				 }
				  else {
					  System.out.println("! Invalid Choice...Enter Correct Choice ");
				  }
			  }  while(true);
				  
			  }
			  else if(aChoice.equals("2")) {
				  AdminLogin.checkLogin();
			  }else if(aChoice.equals("0")) {

				  System.out.println("------THANKYOU FOR VISITING THE QUIZ MASTER'S ADMIN SECTION------- (^-^) ");
			  }
			  break;
			  }else {
				System.out.println("! Invalid Choice...Enter the Choice From above ");
			}
		}while(true);
			  
		}while(getAdminPermission());
			  break;
			  
		}
		case "0":{
			 UserEnhancment.exit();
			 break;
			    
		}
		default:
			System.out.println("! Invalid !Invalid !Invald ");
			
			break;
		}
	   
		
		}while(getPremission());
		
		
	}

	
	private static boolean getUserPermission() {
		 sc = new Scanner(System.in);
			while(true) {
				System.out.println("Do You Want to exit QUIZ MASTER USER SECTION (Yes/No)");
				String ans = sc.next();
				System.out.println("");
				
//				switch (ans) {
//				case "Yes":{
//					        return  false;
//				            }
//				case "No" :{
//					        return  true;
//				}
//
//				default:
//					System.out.println(" Invalid input! Please enter Yes or No. ");
//				}
				if(ans.equalsIgnoreCase("Yes")) {
					return false;
				}else if(ans.equalsIgnoreCase("No")) {
					return true;
				}else {
					System.out.println(" Invalid input! Please enter Yes or No. ");
				}
				
			}
		
	}
	
	private static boolean getAdminPermission() {
		 sc = new Scanner(System.in);
			while(true) {
				System.out.println("Do You Want to exit QUIZ MASTER ADMIN SECTION (Yes/No)");
				String ans = sc.next();
				System.out.println("");
//				switch (ans) {
//				case "Yes":{
//					        return  false;
//				            }
//				case "No" :{
//					        return  true;
//				}
//
//				default:
//					System.out.println(" Invalid input! Please enter Yes or No. ");
//				}
				if(ans.equalsIgnoreCase("Yes")) {
					return false;
				}else if(ans.equalsIgnoreCase("No")) {
					return true;
				}else {
					System.out.println(" Invalid input! Please enter Yes or No. ");
				}
				
			}
		
	}
	
	
	private static boolean getPremission() {
		 sc = new Scanner(System.in);
		while(true) {
			System.out.println("Do You Want to exit QUIZ MASTER APPLICATION (Yes/No)");
			String ans = sc.next();
			System.out.println("");
			
//			switch (ans) {
//			case "Yes":{
//				  System.out.println("    !        SUCCCESSFULLY EXITED          !");
//				        return  false;
//			            }
//			case "No" :{
//				        return  true;
//			}
//
//			default:
//				System.out.println(" Invalid input! Please enter Yes or No. ");
//			}
			if(ans.equalsIgnoreCase("Yes")) {
				System.out.println("    !        SUCCCESSFULLY EXITED          !");
				return false;
			}else if(ans.equalsIgnoreCase("No")) {
				return true;
			}else {
				System.out.println(" Invalid input! Please enter Yes or No. ");
			}
			
		}
		
	}
	
	public static void main(String[] args) throws SQLException {
		get();
		
	}
}
