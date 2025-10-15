package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class ViewScore {

	
	static Scanner sc = null;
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
		try {
		
		sc = new Scanner(System.in);
	
		 
		String id ;
		
		  do { 
			  System.out.println("Enter the Student ID : ");
			  id  = sc.next();
					  
		   if(id.matches("[a-zA-Z]+")) {

			System.out.println("Invalid Input...Enter the valid Input");
			}
		   else { break;}
			
		   }while(true);
		    
		   
		
		  
		   
			con  = ConnectionTest.getConnectionDetails();
			
			pre  = con.prepareStatement	
			("select total_score,grade from score where student_id = ?");
			
			
			pre.setString(1, id);
			ResultSet rs = pre.executeQuery();
			 int i=1;
			 if(rs.next()) {
				
			 while(rs.next()) {
				   System.out.println("Quiz : "+i);
				   
						System.out.println("Total_Score = "+rs.getInt("total_score"));
						System.out.println( "Grade = "+rs.getString("grade"));
						System.out.println("");
						i++;
				 
					}
			
			 }else {
					System.out.println("Student With ID "+id+" doesn't exist  ");
					
				}
		   } catch (SQLException e) {
			
			System.out.println(e.getMessage());
		}finally {
			con.close();

			pre.close();
			
		}
	}



	public static void main(String[] args) throws SQLException {
		getScoreById();
//		getScore();
	}



}

