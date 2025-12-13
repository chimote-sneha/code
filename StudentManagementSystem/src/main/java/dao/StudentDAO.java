package dao;

import java.util.Scanner;

import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import entity.Student;
import jakarta.transaction.Transaction;
import utility.HibernateUtil;

public class StudentDAO {

	public void registerStudent() {
		try(SessionFactory sessionFactory = HibernateUtil.getFactory();
	    		Session session = sessionFactory.openSession();){
		    	Scanner sc = new Scanner(System.in);
			   System.out.println("Enter name");
	    	   String name = sc.next();
	    	   System.out.println("Enter Age");
	    	   int age = sc.nextInt();
	    	   System.out.println("Enter email id");
	    	   String emailId = sc.next();
	    	   System.out.println("Enter password");
	    	   String password = sc.next();
	    	   Student student = new Student(name, age, emailId, password);
	    	   org.hibernate.Transaction transaction = session.beginTransaction();
	    	   session.persist(student);
	    	   transaction.commit();
	    	   System.out.println("Registration Success....");
		}catch(Exception e) {
			e.getStackTrace();
		}
		
	}

	public void fetchStudentById() {
		try(SessionFactory sessionFactory = HibernateUtil.getFactory();
	    		Session session = sessionFactory.openSession();){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter id");
			int id = sc.nextInt();
			Student student =  session.get(Student.class, id);
			if(student!=null)
			 System.out.println(student.getId()+" "+student.getName()+" "+ student.getAge() + ""
					 + student.getEmail() + "");
			
			}catch(Exception e) {
				e.getStackTrace();
			}
		
		
	}

	public void updateStudent() {
		try(SessionFactory sessionFactory = HibernateUtil.getFactory();
				Session session = sessionFactory.openSession();){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter user id");
			int id = sc.nextInt();
			
			
			org.hibernate.Transaction transaction = session.beginTransaction();
			Student student = session.get(Student.class, id);
			if(student == null) {
				System.out.println("student not found");
				return;
			}
            System.out.println(student.getName()+" Enter updated name :");
			
			String name = sc.next();
			
			System.out.println(student.getAge() + "Enter updated age : ");
			int age = sc.nextInt();
			
			System.out.println(student.getEmail()+" Enter updated email id");
			
			String emailId = sc.next();
			
			System.out.println(student.getPassword()+" Enter updated password");
			String password = sc.next();
			
			student.setName(name);
			student.setEmail(emailId);
			student.setPassword(password);
			
			session.persist(student);
			transaction.commit();
			System.out.println("Record Updated...");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}
   
	public void deleteStudent() {
		try (SessionFactory sessionFactory = HibernateUtil.getFactory();
				Session session = sessionFactory.openSession();){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Id");
			int id = sc.nextInt();
			
			org.hibernate.Transaction transaction = session.beginTransaction();
			Student student =  session.get(Student.class, id);
		    if(student!=null) {
		    	session.remove(student);
		    	transaction.commit();
		    	System.out.println("Student removed..");
		    }
		    else
		    	System.out.println("Student not found...");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
