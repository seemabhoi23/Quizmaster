package com.miniproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;


public class EditQuestion {
	static Scanner sc = null;
	public static void getEdit() {
		
		int a=1;
		int b=2;
		
		 sc=new Scanner(System.in);
		System.out.println("Please enter question ID which want edit");
		int qid=sc.nextInt();
		sc.nextLine();
		
		System.out.println("Please select (option 1 or 2) what axactly want to edit");
		System.out.println(a + ". Question Text" + "  " + b + ". Options");
		int choi=sc.nextInt();
		sc.nextLine();
		
		try {
		Connection con=ConnectionTest.getConnectionDetails();
		PreparedStatement pre=con.prepareStatement("Select Questions, Op1, Op2, Op3, Op4, Correct_Ans from Questions where Id=?");
		
		pre.setInt(1, qid);
		ResultSet rs=pre.executeQuery();
		
		if(rs.next()) {
			
		  if(choi==a) {

			System.out.println(rs.getString("Questions"));
		    System.out.println("Please edit this question");
		    
		String fque=sc.nextLine();
		
		PreparedStatement pre1=con.prepareStatement("update Questions set Questions=? where Id=?");
	
		pre1.setString(1, fque);
		pre1.setInt(2, qid);
		
		pre1.executeUpdate();
				
		System.out.println("successfully Updated");
		
		  }else if (choi==b) {
	
		System.out.println(rs.getString("Op1"));
		System.out.println(rs.getString("Op2"));
		System.out.println(rs.getString("Op3"));
		System.out.println(rs.getString("Op4"));
		System.out.println(rs.getString("Correct_Ans"));
		
		System.out.println("Please edit Option 1");
		String op1=sc.nextLine();
		System.out.println("Please edit Option 2");
		String op2=sc.nextLine();
		System.out.println("Please edit Option 3");
		String op3=sc.nextLine();
		System.out.println("Please edit Option 4");
		String op4=sc.nextLine();
		System.out.println("Please edit Currect Option number");
		String op5=sc.nextLine();
		
		PreparedStatement pre1=con.prepareStatement("update Questions set Op1=?, Op2=?, Op3=?, Op4=?, Correct_Ans=? where Id=?");
		
		pre1.setString(1,"1. "+ op1);
		pre1.setString(2,"2. "+ op2);
		pre1.setString(3,"3. "+ op3);
		pre1.setString(4,"4. "+ op4);
		pre1.setString(5, op5);
		pre1.setInt(6, qid);
		
		pre1.executeUpdate();
		System.out.println("successfully Updated");
		System.out.println();
		
		    }else {
			System.out.println("No Question Found with this ID");
		  }
		  System.out.println();
		}
		con.close();
		pre.close();
		rs.close();
//		sc.close();
		
		    }catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	public static void main(String[] args) {
		getEdit();
	}

}
