package com.basementbayoneoneone.dao;

import java.util.List;

import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.domain.Address;





public interface AddressDAO extends GenericDAO<Address, Integer> {
  
	List<Address> findAll();
	






}


