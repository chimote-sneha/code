package com.info.StudentManagementSystem;

import java.util.Scanner;

import dao.StudentDAO;

public class App 
{
    public static void main( String[] args )
    {
    	   StudentDAO student = new StudentDAO();
    		try {
    			Scanner sc = new Scanner(System.in);
    			while (true) {
    				System.out.println("Press 1 for Student registration..");
    				System.out.println("Press 2 for fetch Student by id");
    				System.out.println("Press 3 for update Student");
    				System.out.println("Press 4 for delete Student");
    				System.out.println("Press O for exit");
    				System.out.println("Enter Your Choice");
    				int choice = sc.nextInt();
    				switch (choice) {
    				case 1: student.registerStudent();
    					break;
    				case 2: student.fetchStudentById();
    				    break;
    				case 3: student.updateStudent();
    				    break;
    				case 4: student.deleteStudent();
    				    break;
    				case 0:
    					System.exit(0);
    				}
    			}
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
    	
    }
}
