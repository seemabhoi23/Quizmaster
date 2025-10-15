package com.miniproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;


public class ViewMyScore {
	
	public static void getScore() {
		
		try {
			
			Connection con=ConnectionTest.getConnectionDetails();
		    final String sql="select s.total_score,s.grade  "
				+ "from score s "
				+ "inner join students st "
				+ "on s.student_id=st.student_id "
				+ "where st.username=? and st.passwords=?";
		
		PreparedStatement ps=con.prepareStatement(sql);
		ps.setString(1, StudentLogin.username);
		ps.setString(2, StudentLogin.password);
		
		ResultSet rs=ps.executeQuery();
		
		boolean b=false;
		int i=1;
		while(rs.next()) {
			b=true;
			System.out.println("Quiz : "+i);
			System.out.println("Your Score: " + rs.getInt("total_score"));
			System.out.println("Your grade: " + rs.getString("grade"));
			System.out.println();
			i++;
		}
		if(!b) {
			System.out.println("Enter Valid Username and Password");
		}
			System.out.println();
			
		}catch(Exception e) {
			System.out.println(e.getMessage());
		}
	}

}
