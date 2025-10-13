package com.miniproject;
import java.util.Scanner;


public class AfterAdminLogin {
     
	public static void getSelection() {
		Scanner sc =  new Scanner(System.in);
		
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
		

		
		System.out.println("Please enter your choice from the above");
		try {
		 int sel  = sc.nextInt();
		 if(sel == 7) {
				
			    UserEnhancment.exit();
					  
		}else {
		 
		while(sel !=7) { 
		if( sel>=1 && sel<7) {
		if(sel==a) {
			InsertQuestions.getSaveQuestion(); 
			break;
		  }else if(sel==b){
			DeleteQuestion.getDelete();
			break;
		   }else if(sel ==c) {
			  EditQuestion.getEdit();
			  break;
		   }else if(sel==d) {
			   ViewScore.getScore();
			   break;
		   }else if(sel ==e) {
			   ViewScore.getScoreById();
			   break;
		   }else if(sel == f) {
			   ViewTopScore.displayTopScorers();
			   break;
		   }
		}else {
			System.out.println("Please enter valid choice from the above");
			
			System.out.println("Re-Enter the Choice : ");
			int ch = sc.nextInt();
			if(ch == 7) {
				UserEnhancment.exit();
				break;
			}
			sel = ch;
		
		}
		   
		   
		  
		}
				}
		}catch(Exception i) {
			i.printStackTrace();
		}
	}
}
