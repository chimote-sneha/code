package com.info.MappingOfEntitys;

import java.util.Scanner;
import dao.EntityDAO;


public class App {
	public static void main(String[] args) {
		EntityDAO dao = new EntityDAO();
		Scanner scanner = new Scanner(System.in);
		while (true) {
			System.out.println("Press 1 for creating user");
			System.out.println("Press 2 for fetch user");
			System.out.println("Press 3 for creating Category");
			System.out.println("Press 4 for Adding product");
			System.out.println("Press 5 for fetching the product details");
			System.out.println("Press 6 for fetching student : ");
			System.out.println("Press 0 for exit");
			System.out.println("Enter your choice");
			int choice = scanner.nextInt();
			switch (choice) {
			case 1:
				dao.insert();
				break;
			case 2:
				dao.fetch();
				break;
				
			case 3:
				dao.insertCategory();
				break;
			case 4:
				dao.addProduct();
				break;
			case 5:
				dao.fetchProduct();
				break;
			case 6:
				dao.fetchStudent();
			case 0:
				System.exit(0);
			}
		}
	}

}
