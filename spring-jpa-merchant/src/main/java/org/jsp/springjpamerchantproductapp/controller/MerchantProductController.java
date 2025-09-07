package org.jsp.springjpamerchantproductapp.controller;

import java.util.Scanner;

import org.jsp.springjpamerchantproductapp.MerchantProductConfig;
import org.jsp.springjpamerchantproductapp.dao.MerchantDao;
import org.jsp.springjpamerchantproductapp.dao.ProductDao;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MerchantProductController {
	static Scanner sc=new Scanner(System.in);
	static MerchantDao mdao;
	static ProductDao pdao;
	 static ApplicationContext context=new AnnotationConfigApplicationContext(MerchantProductConfig.class);
static {
		
		mdao=context.getBean(MerchantDao.class);
		pdao=context.getBean(ProductDao.class);
		
	}
	public static void main(String[] args) {
		
		System.out.println("1.save Merchant");
		System.out.println("2.update Merchant");
		System.out.println("3.verify Merchant by phone,password");
		System.out.println("4.verify Merchant by email ,password");
		System.out.println("5.save product");
		System.out.println("6.update product");
		System.out.println("7.find product by merchant id");
		System.out.println("8.find product by brand");
		System.out.println("9.find product by catagory");
		System.out.println("10.find all products");
		System.out.println("=================");
		System.out.println("11.enter your choice");
		while(true) {
			switch(sc.nextInt()) {
//			case 1:{
//				saveMerchant();
//				break;
//				
//			}
			
			}
		}
	}
	

}
