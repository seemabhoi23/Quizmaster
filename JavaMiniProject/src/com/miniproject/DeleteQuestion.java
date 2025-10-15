package com.miniproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;


public class DeleteQuestion {
	
	static Scanner sc = null;
	public static void getDelete() {
		
		 sc=new Scanner(System.in);
		System.out.println("Please enter question ID which want delete");
		int qid=sc.nextInt();
		sc.nextLine();
		
		try {
		Connection con=ConnectionTest.getConnectionDetails();
		PreparedStatement pre=con.prepareStatement("delete from Questions where Id=?");
		
		pre.setInt(1, qid);
		
		pre.executeUpdate();
		System.out.println("Successfully Deleted");
		
		System.out.println();
		
		con.close();
		pre.close();
//		sc.close();
		
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}
	public static void main(String[] args) {
		getDelete();
	}	

}
