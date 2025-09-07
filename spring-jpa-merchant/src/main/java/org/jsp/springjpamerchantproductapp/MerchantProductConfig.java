package org.jsp.springjpamerchantproductapp;

import javax.persistence.EntityManager;
import javax.persistence.Persistence;



import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"org.jsp.springjpamerchantproductapp"})
public class MerchantProductConfig {
	@Bean
	public EntityManager getEntityManager() {
		return Persistence.createEntityManagerFactory("dev").createEntityManager();
		
	}
//	@Bean
//	 public org.jsp.springjpamerchantproductapp.dao.MerchantDao getMerchantDao() {
//		 return new org.jsp.springjpamerchantproductapp.dao.MerchantDao();
//	 }
//		@Bean
//	 public org.jsp.springjpamerchantproductapp.dao.ProductDao getProductDao() {
//		 return new org.jsp.springjpamerchantproductapp.dao.ProductDao();
//	 }

}
