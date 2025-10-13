package com.miniproject;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.LinkedHashSet;
import java.util.Set;


public class ViewTopScore {

    public static final String sql  =
    		                      "(select distinct(st.first_name) as first_name ,st.last_name as last_name , sc.total_score as total_score from students st join score sc on st.student_id = sc.student_id where sc.total_score >= ? order by first_name)";
    
	public static void displayTopScorers() {
		
		try {
			
		Connection con = ConnectionTest.getConnectionDetails();
		PreparedStatement pre  = con.prepareStatement(sql);
		pre.setInt(1,10);
		ResultSet rs = pre.executeQuery();
		
		System.out.println("Top Scoring Students are below...>>> ");
		while(rs.next()) {
			
			
			String first_name = rs.getString("first_name");
			String last_name = rs.getString("last_name");
			int total_score = rs.getInt("total_score");
			
			System.out.println(first_name + " " + last_name + " [ score :- "  + total_score +" ]");
		}
		 
		 
		}catch(Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public static void main(String[] args) {
		
		displayTopScorers();
	}
}
