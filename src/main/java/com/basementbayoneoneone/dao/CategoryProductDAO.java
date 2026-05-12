package com.basementbayoneoneone.dao;

import java.util.List;

import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.domain.CategoryProduct;





public interface CategoryProductDAO extends GenericDAO<CategoryProduct, Integer> {
  
	List<CategoryProduct> findAll();
	






}


