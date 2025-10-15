package com.miniproject;
import java.util.Scanner;


public class AfterAdminLogin {
	static Scanner sc = null;
	public static void getSelection() {

	do {	
		int a=1;
		int b=2;
		int c= 3;
		int d =4;
		int e =5;
		int f =6;
		int g =7;
		
		System.out.println(a + ". Insert New Questions");
		System.out.println(b + ". Delete existing Question");
		System.out.println(c + ". Edit existing Question");
		System.out.println(d + ". View All students score");
		System.out.println(e + ". View Any student");
		System.out.println(f + ". View Top scorer");
		System.out.println(g + ". Exit");
		

		
	        sc = new Scanner(System.in);
		try {
			
			do {
				System.out.println("Please enter your choice from the above");
		       String sel  = sc.next();
		   if(!sel.matches("[a-zA-Z]+")) {
			   
			  if(sel.equals("1")||sel.equals("2")||sel.equals("3")||sel.equals("4")||sel.equals("5")||sel.equals("6")||sel.equals("7")) {
			   if(sel.equals("1")) {
					InsertQuestions.getSaveQuestion(); 
					break;
					
				  }else if(sel.equals("2")){
					DeleteQuestion.getDelete();
					break;
					
				   }else if(sel.equals("3")) {
					  EditQuestion.getEdit();
					  break;
					
				   }else if(sel.equals("4")) {
					   ViewScore.getScore();
					   break;
					  
				   }else if(sel.equals("5")) {
					   ViewScore.getScoreById();
					   break;
					   
					   
				   }else if(sel.equals("6")) {
					   ViewTopScore.displayTopScorers();
					   break;
					   
				   }else if(sel.equals("7")) {
					   System.out.println("------THANKYOU FOR VISITING THE QUIZ MASTER'S ADMIN SECTION------- (^-^) ");
					   break;
				   }
		   }else {
			   System.out.println("!Invalid choice...Please enter choice from the above");
			   System.out.println("");
			   
		   }
			   
		   }else {
			   System.out.println("!Invalid choice...Please enter choice from the above");
			   System.out.println("");
		   }
		 
		 
				
		}while(true);
		}catch(Exception i) {
			i.printStackTrace();
		}
		
	}while(stayLogin());
	}
	private static boolean stayLogin() {
		 sc = new Scanner(System.in);
			while(true) {
				System.out.println("");
				System.out.println("Want to Continue Login Section (Yes/No)");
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
}
