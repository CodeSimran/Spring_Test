package org.jsp.springjpamerchantproductapp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;
import javax.persistence.Query;

import org.jsp.springjpamerchantproductapp.dto.Merchant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Repository
public class MerchantDao {
	@Autowired
	private EntityManager manager;
	
	public Merchant saveMerchant(Merchant merchant) {
		EntityTransaction transaction=manager.getTransaction();
		manager.persist(merchant);
		transaction.begin();
		transaction.commit();
		return merchant;
	}
	public Merchant updateMerchant(Merchant merchant) {
		EntityTransaction transaction=manager.getTransaction();
		Merchant m=manager.find(Merchant.class,merchant.getId());
		if(m!=null) {
			m.setName(merchant.getName());
			m.setPhone(merchant.getPhone());
			m.setEmail(merchant.getEmail());
			m.setPassword(merchant.getPassword());
			transaction.begin();
			transaction.commit();
			return m;
		}
		return null;
	}
 public Merchant findById(int id) {
	 return manager.find(Merchant.class,id);
	 
 }
 public Merchant verifyUser(long phone,String password) {
	 String qry="select m from Merchant m where m.phone=?1 and m.email=?2";
	 Query q=manager.createQuery(qry);
	 q.setParameter(1,phone);
	 q.setParameter(2,password);
	 try {
		 return (Merchant) q.getSingleResult();
	 }
	 catch (NoResultException e) {
		return null;
	}
 }
 public Merchant verifyUser(String email,String password) {
	 String qry="select m from Merchant m where m.phone=?1 and m.email=?2";
	 Query q=manager.createQuery(qry);
	 q.setParameter(1,email);
	 q.setParameter(2,password);
	 try {
		 return (Merchant) q.getSingleResult();
	 }
	 catch (NoResultException e) {
		return null;
	}
 }
}
