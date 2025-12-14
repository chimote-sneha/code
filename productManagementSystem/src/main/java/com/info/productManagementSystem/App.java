package com.info.productManagementSystem;


import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.List;
import java.util.Scanner;

public class App {

    private static void insertProduct(SessionFactory sf, Scanner scanner) {
        System.out.print("Enter product title: ");
        String title = scanner.nextLine();
        System.out.print("Enter product price: ");
        int price = scanner.nextInt();
        scanner.nextLine();

        try (Session session = sf.openSession()) {
            Transaction tx = session.beginTransaction();
            Product p = new Product(title, price);
            session.persist(p);
            tx.commit();
            System.out.println("Product inserted with ID: " + p.getId());
        }
    }

    private static void viewAllProducts(SessionFactory sf) {
        try (Session session = sf.openSession()) {
            List<Product> products = session.createQuery("from Product", Product.class).list();
            if (products.isEmpty()) {
                System.out.println("No products found.");
            } else {
                System.out.println("Products:");
                for (Product p : products) {
                    System.out.println("ID: " + p.getId() + ", Title: " + p.getTitle() + ", Price: " + p.getPrice());
                }
            }
        }
    }

    private static void updateProduct(SessionFactory sf, Scanner scanner) {
        System.out.print("Enter product ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Session session = sf.openSession()) {
            Product p = session.get(Product.class, id);
            if (p == null) {
                System.out.println("Product with ID " + id + " not found.");
            } else {
                System.out.print("Enter new title (current: " + p.getTitle() + "): ");
                String newTitle = scanner.nextLine();
                System.out.print("Enter new price (current: " + p.getPrice() + "): ");
                int newPrice = scanner.nextInt();
                scanner.nextLine();

                Transaction tx = session.beginTransaction();
                p.setTitle(newTitle);
                p.setPrice(newPrice);
                session.update(p);
                tx.commit();
                System.out.println("Product updated.");
            }
        }
    }

    private static void deleteProduct(SessionFactory sf, Scanner scanner) {
        System.out.print("Enter product ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        try (Session session = sf.openSession()) {
            Product p = session.get(Product.class, id);
            if (p == null) {
                System.out.println("Product with ID " + id + " not found.");
            } else {
                Transaction tx = session.beginTransaction();
                session.delete(p);
                tx.commit();
                System.out.println("Product deleted.");
            }
        }
    }

    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure();

        try (SessionFactory sf = configuration.buildSessionFactory(); Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                System.out.println("\n--- Product CRUD Menu ---");
                System.out.println("1. Insert Product");
                System.out.println("2. View All Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine(); // consume leftover newline

                switch (choice) {
                    case 1:
                        insertProduct(sf, scanner);
                        break;
                    case 2:
                        viewAllProducts(sf);
                        break;
                    case 3:
                        updateProduct(sf, scanner);
                        break;
                    case 4:
                        deleteProduct(sf, scanner);
                        break;
                    case 5:
                        running = false;
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
