package org.jsp.merchantapp.dao;

import javax.persistence.EntityManager;
import javax.persistence.EntityTransaction;
import javax.persistence.NoResultException;

import org.jsp.merchantapp.dto.Merchant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class MerchantDao {
	@Autowired
	private EntityManager entityManager;
	
	public Merchant saveMerchant(Merchant merchant) {
		EntityTransaction transaction = entityManager.getTransaction();
		entityManager.persist(merchant);
		transaction.begin();
		transaction.commit();
		return merchant;
		
	}
	
	public Merchant updateMerchant(Merchant merchant) {
		Merchant dbMerchant = entityManager.find(Merchant.class, merchant.getId());
		if(dbMerchant != null) {
			dbMerchant.setName(merchant.getName());
			dbMerchant.setPhone(merchant.getPhone());
			dbMerchant.setEmail(merchant.getEmail());
			dbMerchant.setGst_num(merchant.getGst_num());
			dbMerchant.setPassword(merchant.getPassword());
			EntityTransaction transaction = entityManager.getTransaction();
			transaction.begin();
			transaction.commit();
			return dbMerchant;
			
		}
		return null;
	}

	
	public Merchant verify(long phone, String password) {
		try {
			return (Merchant) entityManager.createQuery("select m from Merchant m where m.phone=?1 and m.password=?2")
					.setParameter(1, phone).setParameter(2, password).getSingleResult();
		} catch (NoResultException m) {
			return null;
		}
	}

	public Merchant verify(String email, String password) {
		try {
			return (Merchant) entityManager.createQuery("select m from Merchant m where m.email=?1 and m.password=?2")
					.setParameter(1, email).setParameter(2, password).getSingleResult();
		} catch (NoResultException m) {
			return null;
		}
	}


}
