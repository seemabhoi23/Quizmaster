package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class InsertQuestions {
	
	static Scanner sc = null;
	
	private static void getInsertQuestion() throws SQLException {
		Connection con  = null;
		PreparedStatement pre  = null;
		PreparedStatement pre2 =null;
		 sc = new Scanner(System.in);
		System.out.println("Enter the Question Text >>");
		String que = sc.nextLine();	
		System.out.println("Enter the option 1>>");
		String op1 =sc.nextLine();
		System.out.println("Enter the option 2>>");
		String op2 =sc.nextLine();
		System.out.println("Enter the option 3>>");
		String op3 =sc.nextLine();
		System.out.println("Enter the option 4>>");
		String op4 =sc.nextLine();
		
	    int corOp = 0  ;
		int i =0;
		try {
		System.out.println("Enter the correct_option>>");
		i =sc.nextInt();
		if(i>=1 && i<=4) {
			corOp =i;
		}else if(corOp==0) {
			
			System.out.println("Enter the option (1-4) ");
		}
		}catch(InputMismatchException e) {
			System.out.println("Invalid input...only accept the number (1-4)");
			
		}
		try {
			con = ConnectionTest.getConnectionDetails();
			pre = con.prepareStatement
					("insert into Questions(Questions,Op1,Op2,Op3,Op4,Correct_Ans)values(?,?,?,?,?,?)");
			pre2 = con.prepareStatement("select * from questions where Questions=?");
			pre2.setString(1,que );
			ResultSet rs = pre2.executeQuery();
			if(rs.next()) {
				System.out.println("Question is already present...Try to add another");
			}
			else {
			
			pre.setString(1, que);
			pre.setString(2, "1. " + op1);
			pre.setString(3, "2. " + op2);
			pre.setString(4, "3. " + op3);
			pre.setString(5, "4. " + op4);
			if(corOp!=0) {
				
                pre.setInt(6, corOp);
			    pre.executeUpdate();
			    System.out.println("Insertion Done for Question");
			
		    }
			}
			
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			
		} finally {
			
			con.close();
			pre.close();
		}
		
		
		
		
	}
	public static void getSaveQuestion() throws SQLException {
		
		
		System.out.print("Enter how many Questions want to add>>");
	      sc = new Scanner(System.in);
		int n =0;
		try {
		
		
		n =sc.nextInt();
		
		
		for(int i=0;i<n;i++) {
	
		getInsertQuestion();
		}
		}
		catch(RuntimeException e) {
			System.out.println("Can't make it...Enter the valid input");
		}
//		finally {
//			sc.close();
//		}
		}
	
	
		public static void main(String[] args) throws SQLException {
			getSaveQuestion();
		}



}
