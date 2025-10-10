package com.miniproject;

import java.util.Scanner;

public class AfterLoginSelection {
	
	public static void getLoginSelection() {
		
		int a=1;
		int b=2;
		
		System.out.println(a + ". Attend Quiz");
		System.out.println(b + ". View Score History");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your choice between 1 or 2");
		
		try {
		int res=sc.nextInt();
		
		if (res==a) {
		  Quiz.getQuiz();
		}else if(res==b) {
			ViewMyScore.getScore();
		}else {
			System.out.println("Invalid Input");
		}
		}catch(Exception e) {
			System.out.println("Please Enter valid choice either 1 or 2");
		}
	}

}
