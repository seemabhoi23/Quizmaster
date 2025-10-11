package com.miniproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class Quiz {
	
	public static int Count=0;

	public static void getQuiz() {
		
		System.out.println("Attempt a Java-related multiple-choice quiz via console.");
		System.out.println();
		
		try {
			
			Connection con=ConnectionTest.getConnectionDetails();
			PreparedStatement pre=con.prepareStatement("select* from Questions");
			
			ResultSet rs=pre.executeQuery();
			
			while(rs.next()) {
				System.out.print(rs.getString(1));
				System.out.println(". " + rs.getString(2));
				System.out.println("   "+rs.getString(3));
				System.out.println("   "+rs.getString(4));
				System.out.println("   "+rs.getString(5));
				System.out.println("   "+rs.getString(6));
				System.out.println();
				int ans=rs.getInt(7);
				
				Scanner sc =new Scanner(System.in);
				System.out.println("Please Entet correct Answer");
				try {
				int ch=sc.nextInt();
				
				if(ch>=1 && ch<=4) {
		
				  if(ch==ans){
					System.out.println("Correct");
					Count++;
				
				    }else {
					System.out.println("Wrong");
					System.out.println(ans);
				  }
				}
				
				sc.close();
				con.close();
				pre.close();
				rs.close();
				
				}catch(Exception e) {
					System.out.println("Please enter valid option in between 1-4");
				}
		       System.out.println();	
			}
				
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		ScoreAndGrade.getStoredDetail();
	}
	public static void main(String[] args) {
		getQuiz();
			
	}
}
