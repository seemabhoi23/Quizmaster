package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ViewScore {

	
	
	public static void getScore() throws SQLException {
		Connection con =null;
		ResultSet rs = null;
		PreparedStatement pre = null;
	   try {
	   
	    con = ConnectionTest.getConnectionDetails();
		
		pre = con.prepareStatement("select*from score order by total_score");
		 
		 rs  = pre.executeQuery();
		while(rs.next()) {
			
			System.out.print("Stuent_ID = "+rs.getInt("student_id") +"|");
			System.out.print("Total_Score = "+rs.getInt("total_score")+ "|");
			System.out.println("Grade = "+rs.getString("grade")+"|");
			
			
		}
		
		
	} catch (SQLException e) {
		
		System.out.println(e.getMessage());
	}finally {
		con.close();
		rs.close();
		pre.close();
	}
		
	}
	public static void getScoreById() throws SQLException {
		
		Connection con = null;
		PreparedStatement pre = null;
		
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Student ID : ");
		int id = 0 ;
		try {
		id = sc.nextInt();
		}catch(InputMismatchException i) {
			System.out.println("Invalid Input...Enter the valid Input");
		}
		
		   try {
		   
			con  = ConnectionTest.getConnectionDetails();
			
			pre  = con.prepareStatement	
			("select total_score,grade from score where student_id = ?");
			
			ResultSet rs = null;
			if(id !=0) {
			 pre.setInt(1, id);
			 
			  rs = pre.executeQuery();
			}
		   
	     try {
			 boolean exist=rs.next();
			 if(exist) {
				 
					
						System.out.println("Total_Score = "+rs.getInt("total_score"));
						System.out.println( "Grade = "+rs.getString("grade"));
						
						
					}else {
						System.out.println("Student With ID "+id+" doesn't exist  ");
					}

	    	 
	     }catch(NullPointerException n) {
	    	System.out.println("");
	    	 
	     }
			
			
			
		} catch (SQLException e) {
			
			System.out.println(e.getMessage());
		}finally {
			con.close();
//			sc.close();
			pre.close();
			
		}
			
		}
	public static void main(String[] args) throws SQLException {
//		getScoreById();
		getScore();
	}



}
