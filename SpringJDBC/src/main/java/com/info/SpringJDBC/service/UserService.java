package com.info.SpringJDBC.service;

import java.beans.Transient;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.info.SpringJDBC.entity.User;
import com.info.SpringJDBC.repo.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class UserService {
	@Autowired
	UserRepository repo;
	 
	
	@Transactional
	public void saveUser() {
		Scanner sc = new Scanner(System.in);
		 System.out.println("Enter the name of the user");
		 String name = sc.next();
		 System.out.println("Enter the email of the user");
		 String email = sc.next();
		 System.out.println("Enter the password of the user");
		 String password = sc.next();
		 
		 User user1 = new User( name, email, password);
		 
		
	   
		
	}
	
	public void DeleteUser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id you want to delete");
		int id = sc.nextInt();
		repo.deleteById(id);
		
	}
	
	 public List<User> getUserList(){
		   return repo.findAll();
	   } 
	 
	public void updateUser() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the id you want to update");
		int id = sc.nextInt();
        Optional<User> user1 =repo.findById(id);
        System.out.println(user1.get().getId() + " " + user1.get().getName() + " " + user1.get().getEmail() + " " + user1.get().getPassword());
        System.out.println("Update the details");
        System.out.println("Enter the name");
        String name = sc.next();
        System.out.println("Enter the email");
        String email = sc.next();
        System.out.println("Enter the password");
        String password = sc.next();
        
        User updateduser = new User(id, name, email, password);
        repo.save(updateduser);
		
		
		
	}
	 
}
