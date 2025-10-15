package com.miniproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;


public class Quiz {
	
	public static int Count=0;

	public static void getQuiz() throws SQLException {
		
		System.out.println("Attempt a Java-related multiple-choice quiz via console.");
		System.out.println();
		Connection con = null;
		PreparedStatement pre = null;
		ResultSet rs = null;
		Scanner sc = null;
		 int i =1;
		try {
			
			 con=ConnectionTest.getConnectionDetails();
			 pre=con.prepareStatement("select* from Questions order by RAND()");
			
			 rs=pre.executeQuery();
		
			while(rs.next()) {
//				System.out.print(rs.getString(1));
				
				
				
				System.out.println(i+". " + rs.getString(2));
				System.out.println("   "+rs.getString(3));
				System.out.println("   "+rs.getString(4));
				System.out.println("   "+rs.getString(5));
				System.out.println("   "+rs.getString(6));
				System.out.println();
				int ans=rs.getInt(7);
				
				i++;
				 sc = new Scanner(System.in);
				System.out.println("Please Enter Answer : ");
				
				int ch=sc.nextInt();
				
				if(ch>=1 && ch<=4) {
		
				  if(ch==ans){
					System.out.println("Correct");
					Count++;
				
				    }else {
					System.out.println("Wrong");
					System.out.println("Correct answer is >> "+ans);
				  }
				}else {
					
					System.out.println("Please enter valid option in between 1-4");
					
					
					do {
					System.out.println("Re-enter the valid option : ");
					 int retry = sc.nextInt();
					
						if(retry>=1 && retry<=4) {
							
							if(retry==ans){
								System.out.println("Correct");
								Count++;
							  
							    }else {
								System.out.println("Wrong");
								System.out.println("Correct answer is >> "+ans);
							  }
						
							break;
						}
							  
					}while(true);
					
				}
				
		       System.out.println();	
			}
				
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}finally {
			con.close();
			pre.close();
			rs.close();
//			sc.close();
		}
		System.out.println("-----Quiz Summary-----"+"\n");
		
		System.out.println("Total Questions : "+(i-1));
		System.out.println("Correct Answers : "+Count);
		System.out.println("Wrong Answers   : " +((i-1)-Count));
		ScoreAndGrade.getStoredDetail();
		System.out.println();
	}
	public static void main(String[] args) throws SQLException {
		getQuiz();
			
	}
}
