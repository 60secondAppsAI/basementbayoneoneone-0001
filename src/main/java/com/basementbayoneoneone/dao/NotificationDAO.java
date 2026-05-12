package com.basementbayoneoneone.dao;

import java.util.List;

import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.domain.Notification;





public interface NotificationDAO extends GenericDAO<Notification, Integer> {
  
	List<Notification> findAll();
	






}


