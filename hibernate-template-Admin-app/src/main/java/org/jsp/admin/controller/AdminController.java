package org.jsp.admin.controller;

import java.util.Scanner;

import org.jsp.admin.dao.AdminDao;
import org.jsp.admin.dto.Admin;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class AdminController {
	static AdminDao adminDao;
	static Scanner s = new Scanner(System.in);
	
	static {
		ApplicationContext context = new ClassPathXmlApplicationContext("admin-cfg.xml");
		adminDao = context.getBean(AdminDao.class);
	}
	
	public static void main(String[] args) {
		System.out.println("1.Save Admin");
		System.out.println("2.Update Admin");
		System.out.println("3.Find Admin by id");
	
		System.out.println("Enter your choice:");
		switch(s.nextInt()) {
		case 1:{
			save();
			
			break;
		}
		case 2:{
			update();
			break;
		}
		case 3:{
			findById();
			break;
		}
		
		default:{
			System.err.println("Invalid Choice");
			break;
		}
		}
		
	
	}

	public static void save() {
		System.out.println("Enter the name ,phone,email,password to add Admin");
		Admin m = new Admin();
		m.setName(s.next());
		m.setPhone(s.nextLong());
		m.setEmail(s.next());
		m.setPassword(s.next());
		m = adminDao.saveAdmin(m);
		System.out.println("Admin Added with id "+m.getId());
	
	}
	
  public static void update() {
	  System.out.println("Enter the id to update Admin Details");
	  int admin_id = s.nextInt();
	  System.out.println("Enter the name,phone,email,password to add admin");
	  Admin m = new Admin();
	  m.setId(admin_id);
	  m.setName(s.next());
	  m.setPhone(s.nextLong());
	  m.setEmail(s.next());
	  m.setPassword(s.next());
	  m = adminDao.updateAdmin(m);
	  if(m != null) {
		  System.out.println("Admin Updated with Id "+m.getId());
	  }else {
		  System.out.println("Invalid Admin Id");
	  }
  }
	

  public static void findById() {
	  System.out.println("Enter the Admin id to find Admin");
	  int id = s.nextInt();
	  Admin m = adminDao.findById(id);
	  if(m != null) {
		  System.out.println("Admin Id"+m.getId());
		  System.out.println("Admin Name"+m.getName());
		  System.out.println("Phone"+m.getPhone());
		  System.out.println("Email"+m.getEmail());
		  
	  }else {
		  System.err.println("Invalid Admin Id");
	  }
  }


}
