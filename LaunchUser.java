
	
	package com.tap.utility;

	import java.util.Scanner;

	import com.tap.DAOImpl.userDAOImpl;
	import com.tap.model.user;

	public class LaunchUser {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.println("===== USER INSERT =====");

	        System.out.print("Enter Username: ");
	        String username = sc.next();

	        System.out.print("Enter Password: ");
	        String password = sc.next();

	        System.out.print("Enter Email: ");
	        String email = sc.next();

	        sc.nextLine(); // consume leftover newline

	        System.out.print("Enter Address: ");
	        String address = sc.nextLine();

	        System.out.print("Enter Role: ");
	        String role = sc.next();

	        // Create User Object
	        user u = new user(username, password, email, address, role);

	        // DAO Call
	        userDAOImpl dao = new userDAOImpl();
	        dao.addUser(u);

	        // Output
	        System.out.println("\nUser Added Successfully");
	        System.out.println(u);

	        sc.close();
	    }
	}


