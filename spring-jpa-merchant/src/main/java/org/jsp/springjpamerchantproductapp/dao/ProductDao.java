package org.jsp.springjpamerchantproductapp.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;

import org.jsp.springjpamerchantproductapp.dto.Merchant;
import org.jsp.springjpamerchantproductapp.dto.Product;
import org.jsp.springjpamerchantproductapp.dto.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ProductDao {
	@Autowired
	private EntityManager manager;
	  
	
	public Product saveProduct(Product products,int mid) {
		EntityTransaction transaction=manager.getTransaction();
		Merchant m=manager.find(Merchant.class,mid);
		if(m!=null) {
	    List<Product> p=m.getProducts();
	    p.add(products);
	    m.setProducts(p);
		manager.persist(products);
		transaction.begin();
		transaction.commit();
		return products;
		}
		return null;
	}
	
	public Product updateProduct(Product product) {
		EntityTransaction transaction=manager.getTransaction();
		Product p=manager.find(Product.class,product.getId());
		if(p!=null) {
			p.setName(product.getName());
			p.setBrand(product.getBrand());
			p.setCatagory(product.getCatagory());
			p.setDescription(product.getDescription());
			p.setCost(product.getCost()); 
			transaction.begin();
			transaction.commit();
			return p;
		}
		return null;
	}
	public List<Product> findProductsByMerchantId(int mid){
		String qry="select p from Product p where p.merchant.id=?1";
		Query q=manager.createQuery(qry);
		q.setParameter(1,mid);
		return q.getResultList();
		
	}
	public  List<Product> findProductByCatagery(String catagory){
		String qry="select p from Product p where p.catagory=?1";
		Query q=manager.createQuery(qry);
		q.setParameter(1,catagory);
		return q.getResultList();
	}
	public  List<Product> findProductByBrand(String brand){
		String qry="select p from Product p where p.brand=?1";
		Query q=manager.createQuery(qry);
		q.setParameter(1,brand);
		return q.getResultList();
	}
	public List<Product> findAllProducts(Product product){
		String qry="select * from Product";
		Query q=manager.createQuery(qry);
		
		return q.getResultList();
		
		
	}
}
