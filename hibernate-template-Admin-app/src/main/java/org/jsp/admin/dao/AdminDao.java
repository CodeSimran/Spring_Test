package org.jsp.admin.dao;

import javax.transaction.Transactional;

import org.jsp.admin.dto.Admin;
import org.springframework.orm.hibernate5.HibernateTemplate;

public class AdminDao {
  private HibernateTemplate template;
  
  @Transactional
  public Admin saveAdmin(Admin m) {
	  template.save(m);
	  return m;
  }
  
  @Transactional
  public Admin updateAdmin(Admin m) {
	  Admin dbm = template.get(Admin.class, m.getId());
	  if(dbm != null) {
		  dbm.setName(m.getName());
		  dbm.setPhone(m.getPhone());
		  dbm.setEmail(m.getEmail());
		  dbm.setPassword(m.getPassword());
		  template.update(dbm);
		  return dbm;
	  }
	  return null;
  }
  
  public Admin findById(int id) {
	  return template.get(Admin.class, id);
  }
 
  
  public Admin delete(Admin m) {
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
