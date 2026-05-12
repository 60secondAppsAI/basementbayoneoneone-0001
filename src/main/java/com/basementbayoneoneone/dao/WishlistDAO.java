package com.basementbayoneoneone.dao;

import java.util.List;

import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.domain.Wishlist;





public interface WishlistDAO extends GenericDAO<Wishlist, Integer> {
  
	List<Wishlist> findAll();
	






}


