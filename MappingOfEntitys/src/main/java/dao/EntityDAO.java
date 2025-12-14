package dao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import entity.Category;
import entity.Course;
import entity.Passport;
import entity.Product;
import entity.Student;
import entity.User;
import utility.HibernateUtil;

public class EntityDAO {

	public void fetch() {
		SessionFactory sessionFactory = HibernateUtil.getFactory();
		try (Session session = sessionFactory.openSession();) {
			User user = session.get(User.class, 1);
			System.out.println(user.getName());
			Passport passport = user.getPassport();
			System.out.println(passport.getPassportNo());
		} catch (Exception e) {
			e.printStackTrace();
		} // TODO Auto-generated method stub

	}

	public void insert() {
		SessionFactory sessionFactory = HibernateUtil.getFactory();
		try (Session session = sessionFactory.openSession();) {
			Transaction transaction = session.beginTransaction();
			User user = new User();
			user.setName("Atul");
			Passport passport = new Passport();
			passport.setPassportNo("A1000001");
			passport.setUser(user);
			user.setPassport(passport);
			session.persist(user);
			transaction.commit();
			System.out.println("Record Saved...");
		} catch (Exception e) {
			e.printStackTrace();
		} // TODO Auto-generated method stub

	}

	public void insertCategory() {
		SessionFactory sessionFactory = HibernateUtil.getFactory();
		Scanner sc = new Scanner(System.in);
		try(Session session = sessionFactory.openSession();){
			Transaction transaction = session.beginTransaction();
			System.out.println("Enter category name..");
			String name = sc.next();
			Category c = new Category();
			c.setName(name);
			
			session.persist(c);
			transaction.commit();
			System.out.println("Category saved...");
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}

	public void addProduct() {
		 SessionFactory sessionFactory = HibernateUtil.getFactory();
		Scanner sc = new Scanner(System.in);
		try (Session session = sessionFactory.openSession();){
		   System.out.println("Enter category id");
		   int categoryId = sc.nextInt();
		   Category c = session.get(Category.class, categoryId);
		   if(c!=null) {
			   Transaction transaction = session.beginTransaction();
			   System.out.println("Enter product title");
			   String title = sc.next();
			   System.out.println("Enter product price");
			   int price = sc.nextInt();
			   Product p = new Product();
			   p.setName(title);
			   p.setCategory(c);
			   session.persist(p);
			   transaction.commit();
			   System.out.println("Product saved...");
		   }
		   else
			   System.out.println("Category Not Found");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	

	public void fetchProduct() {
		SessionFactory sessionFactory = HibernateUtil.getFactory();
		try (Session session = sessionFactory.openSession();){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter category id");
			int categoryId = sc.nextInt();
			Category category =  session.get(Category.class, categoryId);
		    if(category != null) {
		    	String Name=  category.getName();
		    	List<Product> productList =  category.getProductList();
		    	System.out.println(Name);
		    	for(Product p : productList)
		    		System.out.println(p.getName()+" "+p.getId());
		    }
		    else
		    	System.out.println("Category not found");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	}

	public void fetchStudent() {
		// TODO Auto-generated method stub
		SessionFactory sessionFactory = HibernateUtil.getFactory();
		try (Session session = sessionFactory.openSession();){
	       Scanner sc = new Scanner(System.in);
	       System.out.println("Enter student name");
	       String name = sc.next();
	       
	       Course c1 = new Course();
	       c1.setCourseName("Java FullStack");
	       
	       Course c2 = new Course();
	       c2.setCourseName("MERN FullStack");
	       
	       Student s1 = new Student();
	       s1.setName(name);
	       
	       List<Course> courseList = new ArrayList<Course>();
	       courseList.add(c1);
	       courseList.add(c2);
	       s1.setCourseList(courseList);
	       
	       Transaction transaction = session.beginTransaction();
	       session.persist(s1);
	       transaction.commit();
	       System.out.println("Record saved...");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}

}
