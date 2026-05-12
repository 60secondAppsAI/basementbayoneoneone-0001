package com.basementbayoneoneone.dao;

import java.util.List;

import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.domain.Category;





public interface CategoryDAO extends GenericDAO<Category, Integer> {
  
	List<Category> findAll();
	






}


