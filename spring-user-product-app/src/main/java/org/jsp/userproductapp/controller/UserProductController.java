package org.jsp.userproductapp.controller;

import java.util.List;
import java.util.Scanner;

import org.jsp.userproductapp.UserProductConfig;
import org.jsp.userproductapp.dao.ProductDao;
import org.jsp.userproductapp.dao.UserDao;
import org.jsp.userproductapp.dto.Product;
import org.jsp.userproductapp.dto.User;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class UserProductController {

	private static Scanner s = new Scanner(System.in);
	private static UserDao userDao;
	private static ProductDao productDao;

	static {
		ApplicationContext context = new AnnotationConfigApplicationContext(UserProductConfig.class);
		userDao = context.getBean(UserDao.class);
		productDao = context.getBean(ProductDao.class);
	}

	public static void main(String[] args) {

		System.out.println("1.Save User");
		System.out.println("2.Update User");
		System.out.println("3.Find User by Id");
		System.out.println("4.Find User by phone and password");
		System.out.println("5.Find User by email and password");
		System.out.println("6.Save Product");
		System.out.println("7.Update Product ");
		System.out.println("8.Find Products by User id");
		System.out.println("9.Find Produts by brand");
		System.out.println("10.Find Products by category");
		System.out.println("Enter the choice");
		switch (s.nextInt()) {
		case 1: {
				save();
			break;
		}
		case 2: {
				update();
			break;
		}
		case 3: {
				findById();
			break;
		}
		case 4: {
			verifyUserByPhone();
			break;
		}
		case 5: {
			verifyUserByEmail();
			break;
		}
		case 6: {
			saveProduct();
			break;
		}
		case 7: {
			updateProduct();
			break;
		}
		case 8: {
			findProductByUserId();
			break;
		}
		case 9: {
			findProductByProductsBrand();
			break;
		}
		case 10: {
			findProductByProductsCategory();
			break;
		}
		default: {
			System.err.println("Invalid choice");
			break;
		}
		}
	}
	
	public static void save() {
		System.out.println("Enter the name,phone,email and password ");
		User u = new User();
		u.setName(s.next());
		u.setPhone(s.nextLong());
		u.setEmail(s.next());
		u.setPassword(s.next());
		u = userDao.saveUser(u);
		System.out.println("User saved with Id: "+ u.getId());
	}
	
	public static void update() {
		System.out.println("Enter the User id to update the user details");
		int mid = s.nextInt();
		System.out.println("Enter the name,phone,email and password ");
		User m = new User();
		m.setId(mid);
		m.setName(s.next());
		m.setPhone(s.nextLong());
		m.setEmail(s.next());
		m.setPassword(s.next());
		m = userDao.updateUser(m);
		if( m != null)
			System.out.println("User updated  with Id: "+m.getId());
		else
			System.out.println("Cannot Update User as entered Id is invalid");
	}
	public static void findById() {
		System.out.println("Enter the User Id to display details");
		int mid = s.nextInt();
		User m = userDao.findById(mid);
		if(m != null) {
			System.out.println("User Id: "+m.getId());
			System.out.println("User Name: "+m.getName());
			System.out.println("User Number: "+m.getPhone());
			System.out.println("Email Id: "+m.getEmail());
		}
		else {
			System.err.println("You have entered an Invalid User Id");
		}
	}
	public static void verifyUserByPhone() {
		System.out.println("Enter the User Phone and Password to display user details");
		long phone = s.nextLong();
		String password = s.next();
		
		User m = userDao.verifyUser(phone, password);
		if(m != null) {
			System.out.println("Verification Successfull");
			System.out.println("User Id: "+m.getId());
			System.out.println("User Name: "+m.getName());
			System.out.println("User Number: "+m.getPhone());
			System.out.println("Email Id: "+m.getEmail());
		}
		else {
			System.err.println(" Invalid User Phone or Password");
		}
		}
	public static void verifyUserByEmail() {
		System.out.println("Enter the User Email and Password to display User details");
		String email = s.next();
		String password = s.next();
		
		User m = userDao.verifyUser(email, password);
		if(m != null) {
			System.out.println("Verification Successfull");
			System.out.println("User Id: "+m.getId());
			System.out.println("User Name: "+m.getName());
			System.out.println("User Number: "+m.getPhone());
			System.out.println("Email Id: "+m.getEmail());
		}
		else {
			System.err.println(" Invalid User email or Password");
		}
		}
	
	public static void saveProduct() {
		System.out.println("Enter the user id to add Product details");
		int user_id = s.nextInt();
		System.out.println("Enter the Product name,brand,category,description and cost");
		Product p = new Product();
		p.setName(s.next());
		p.setBrand(s.next());
		p.setCategory(s.next());
		p.setDescription(s.next());
		p.setCost(s.nextDouble());
		p=productDao.saveProduct(p, user_id);
		if(p != null)
			System.out.println("Product added with  id: "+p.getId());
		else
			System.out.println("Cannot add Product as user Id is invalid");
	}
	public static void updateProduct() {
		System.out.println("Enter the Product id to Update Product"); 
		int id= s.nextInt();
		System.out.println("Enter the name,brand,category,description and cost to update");
		Product p = new Product();
		p.setId(id);
		p.setName(s.next());
		p.setBrand(s.next());
		p.setCategory(s.next());
		p.setDescription(s.next());
		p.setCost(s.nextDouble());
		p = productDao.updateProduct(p);
		if (p != null)
			System.out.println(" Product with id: " + p.getId()+ " updated");
		else
			System.out.println("Cannot update Product as Product Id is invalid");
	}
	public static void findProductByUserId() {
		System.out.println("Enter the User Id to display the Product details");
		int user_id =  s.nextInt();
		List<Product> products = productDao.findProductByUserId(user_id);
		if(products.size()>0) {
			for(Product p:products) {
				System.out.println("Product name: "+p.getName());
				System.out.println("Brand: "+p.getBrand());
				System.out.println("Category: "+p.getCategory());
				System.out.println("Description: "+p.getDescription());
				System.out.println("Cost: "+p.getCost());
				System.out.println("-----------------------");
			}
		}
		else {
			System.err.println("Invalid User id");
		}
				
	}
	public static void findProductByProductsBrand() {
		System.out.println("Enter the Product brand to display the Product details");
		String brand = s.next();
		List<Product> products = productDao.findProductByBrand(brand);
		if(products.size()>0) {
			for(Product p:products) {
				System.out.println("Product name: "+p.getName());
				System.out.println("Brand: "+p.getBrand());
				System.out.println("Category: "+p.getCategory());
				System.out.println("Description: "+p.getDescription());
				System.out.println("Cost: "+p.getCost());
				System.out.println("-----------------------");
			}
		}
		else {
			System.err.println("Invalid  brand");
		}
	}
	public static void findProductByProductsCategory() {
		System.out.println("Enter the Product category to display the Product details");
		String category = s.next();
		List<Product> products = productDao.findProductByCategory(category);
		if(products.size()>0) {
			for(Product p:products) {
				System.out.println("Product name: "+p.getName());
				System.out.println("Brand: "+p.getBrand());
				System.out.println("Category: "+p.getCategory());
				System.out.println("Description: "+p.getDescription());
				System.out.println("Cost: "+p.getCost());
				System.out.println("-----------------------");
			}
		}
		else {
			System.err.println("Invalid  category ");
		}
	}
	
}