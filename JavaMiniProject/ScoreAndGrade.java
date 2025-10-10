package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ScoreAndGrade extends Quiz{
	
	static String grade;
	
	public static void getScoreDetails() {
		
		System.out.println("Your Marks: " + Quiz.Count);

	}
	public static void getGradeDetails() {
		
		if(Quiz.Count >=8) {
			grade="A";
			System.out.println("Your grade: " + grade);
		}else if (Quiz.Count >=5) {
			grade="B";
			System.out.println("Your grade: " + grade);
		}else {
			grade="C";
			System.out.println("Your grade: " + grade);
		}
		
	}
	public static void getStoredDetail() {
	
		try {
		Connection con=ConnectionTest.getConnectionDetails();
		PreparedStatement pre1=con.prepareStatement("select student_id from students where username=?");
		PreparedStatement pre=con.prepareStatement("insert into score(student_id,total_score,grade)values(?,?,?)");
	
		pre1.setString(1, StudentLogin.username);
		
		ResultSet rs=pre1.executeQuery();
		
		if(rs.next()) {
			int studentId=rs.getInt("student_id");
		
		pre.setInt(1, studentId);
		pre.setInt(2, Quiz.Count);
		pre.setString(3, grade);
		
		int res=pre.executeUpdate();
		System.out.println("Successfullty attend Quiz");
		}else {
			System.out.println("Student not found");		
		}
		
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
		
		getScoreDetails();
		getGradeDetails();
		
	}
	public static void main(String[] args) {
	
		getStoredDetail();
	}

}
