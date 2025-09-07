package org.jsp.merchant.dao;

import org.jsp.merchant.dto.Merchant;
import org.springframework.orm.hibernate5.HibernateTemplate;
import org.springframework.transaction.annotation.Transactional;

public class MerchantDao {

	private HibernateTemplate template;

	@Transactional
	public Merchant saveMerchant(Merchant m) {
		template.save(m);
		return m;
	}
	@Transactional
	public Merchant updateMerchant(Merchant m) {
		Merchant dbm = template.get(Merchant.class, m.getId());
		if (dbm != null) {
			dbm.setName(m.getName());
			dbm.setPhone(m.getPhone());
			dbm.setEmail(m.getEmail());
			dbm.setPassword(m.getPassword());
			template.update(dbm);
			return dbm;
		}
		return null;
	}

	public Merchant findById(int id) {
		return template.get(Merchant.class, id);
	}
	public Merchant delete(Merchant m) {
		template.clear();
		return m;
	}

	public HibernateTemplate getTemplate() {
		return template;
	}

	public void setTemplate(HibernateTemplate template) {
		this.template = template;
	}

}
