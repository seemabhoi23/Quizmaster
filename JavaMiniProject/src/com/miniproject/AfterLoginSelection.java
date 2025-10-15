package com.miniproject;

import java.util.Scanner;

public class AfterLoginSelection {
	static Scanner sc = null;
	
	public static void getLoginSelection() {
		
		int a=1;
		int b=2;
		int c=3;
		int d=4;
		do {
		System.out.println(a + ". Attend Quiz");
		System.out.println(b + ". View Score History");
		System.out.println(c + ". View Top Scorer");
		System.out.println(d + ". Exit");
		
		 sc=new Scanner(System.in);
		System.out.println("Please enter your choice from the above options (1-4) ");
		
		
		try {
		int res=sc.nextInt();
		System.out.println("");
		
		if (res==a) {
		  Quiz.getQuiz();
		  
		  
		}else if(res==b) {
			ViewMyScore.getScore();
			
		}else if(res==c) {
			ViewTopScore.displayTopScorers();
			System.out.println("");
			
		}else if(res==d) {
			  System.out.println("------THANKYOU FOR VISITING THE QUIZ MASTER'S USER SECTION------- (^-^) ");
          break;
		}
		else {
			System.out.println("Invalid Input");
		}
		}catch(Exception e) {
			System.out.println("Please Enter valid choice (1-4)");
		}

	}while(stayLogin());
	}
	
	private static boolean stayLogin() {
		 sc = new Scanner(System.in);
			while(true) {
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
