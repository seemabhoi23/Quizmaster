package com.miniproject;
import java.util.Scanner;


public class AfterAdminLogin {

	public static void getSelection() {
		
		int a=1;
		int b=2;
		
		System.out.println(a + ". Edit Question and Options");
		System.out.println(b + ". Delete Question");
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Please enter your choice between 1 or 2");
		int sel=sc.nextInt();
		
		if(sel==a) {
			EditQuestion.getEdit();
		  }else if(sel==b){
			DeleteQuestion.getDelete();
		   }else {
			System.out.println("Please enter valid choice either 1 or 2");
		}
		sc.close();
	}
}
