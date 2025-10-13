package com.miniproject;

import java.util.Scanner;
 
public class UserEnhancment {
	
	  static Scanner sc = null;
	
	public static void getUserEnhancmentDetails() {
//        boolean continueApp = true;
        sc = new Scanner(System.in);
        while(true) {
		System.out.println("=== QUIZ MASTER APPLICATION ===");
        System.out.println("1. Register");
        System.out.println("2. Login");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();


        switch (choice) {
        case 1:{
            // registration logic here
            System.out.println("Student registration...");
            break;
               }
        case 2:{
            // student login logic here
            System.out.println("Student login...");
            break;
                 }
        case 3:{
            // admin login logic here
            System.out.println("Admin panel...");
            break;
               }
        case 4:{
            System.out.println("Exiting the application...");
//            continueApp = false;
            break;
            }
        default:{
            System.out.println("Invalid choice! Please try again.");
                 }
        }
        }
	}
	
	public static boolean retryOption(String operationName) {
        while (true) {
            System.out.print("\n" + operationName + " failed. Do you want to retry? (Yes/No): ");
            String choice = sc.nextLine().trim().toUpperCase();

            switch (choice) {
                case "Yes":
                    return true;   // retry operation
                case "No":
                    System.out.println("Returning to main menu...");
                    return false;  // go back to main menu
                default:
                    System.out.println(" Invalid input! Please enter Y or N. ");
            }
        }
	}
	
	public static void exit() {
		
		System.out.println("------THANKYOU FOR VISITING THE QUIZ MASTER------- (^-^)");
		
	}
	public static void main(String[] args) {
		getUserEnhancmentDetails();
		
	}
}

