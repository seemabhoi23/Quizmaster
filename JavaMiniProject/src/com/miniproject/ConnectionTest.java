package com.miniproject;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionTest {
	
	public static final String Driver_Name = "com.mysql.cj.jdbc.Driver";
	public static final String Driver_url = "jdbc:mysql://localhost:3306/project";
	public static final String username = "root";
	public static final String password = "Mohit@#123";
	
	
	static Connection connection = null;
	public static Connection getConnectionDetails() {
		
		try {
			
			Class.forName(Driver_Name);
			connection = DriverManager.getConnection(Driver_url, username, password);
			
			}catch(Exception e) {
			
		    e.printStackTrace();
		}
		
		return connection;
		
		
	}

}
