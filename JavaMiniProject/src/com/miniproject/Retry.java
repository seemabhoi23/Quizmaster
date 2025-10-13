package com.miniproject;

import java.sql.SQLException;
import java.util.Scanner;

public class Retry {
	
	public static void retryAdminLogin() throws SQLException {
		System.out.println("DO You Want to retry...(Yes/No)");
		int a = 1;
		int b = 2;
		
		System.out.println(a+"Yes");
		System.out.println(b+"No");
		
		Scanner sc = new Scanner(System.in);
		int choice = sc.nextInt();
		
		switch (choice) {
		case 1:
              AdminLogin.checkLogin();			
			break;
        case 2 : 
        	  UserEnhancment.exit();
		default:
			System.out.println("Invalid Choice...");
			break;
		}
		
		
		
	}

}
