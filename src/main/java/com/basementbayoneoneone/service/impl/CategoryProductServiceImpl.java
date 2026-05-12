package com.basementbayoneoneone.service.impl;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;



import com.basementbayoneoneone.dao.GenericDAO;
import com.basementbayoneoneone.service.GenericService;
import com.basementbayoneoneone.service.impl.GenericServiceImpl;
import com.basementbayoneoneone.dao.CategoryProductDAO;
import com.basementbayoneoneone.domain.CategoryProduct;
import com.basementbayoneoneone.dto.CategoryProductDTO;
import com.basementbayoneoneone.dto.CategoryProductSearchDTO;
import com.basementbayoneoneone.dto.CategoryProductPageDTO;
import com.basementbayoneoneone.dto.CategoryProductConvertCriteriaDTO;
import com.basementbayoneoneone.dto.common.RequestDTO;
import com.basementbayoneoneone.dto.common.ResultDTO;
import com.basementbayoneoneone.service.CategoryProductService;
import com.basementbayoneoneone.util.ControllerUtils;





@Service
public class CategoryProductServiceImpl extends GenericServiceImpl<CategoryProduct, Integer> implements CategoryProductService {

    private final static Logger logger = LoggerFactory.getLogger(CategoryProductServiceImpl.class);

	@Autowired
	CategoryProductDAO categoryProductDao;

	


	@Override
	public GenericDAO<CategoryProduct, Integer> getDAO() {
		return (GenericDAO<CategoryProduct, Integer>) categoryProductDao;
	}
	
	public List<CategoryProduct> findAll () {
		List<CategoryProduct> categoryProducts = categoryProductDao.findAll();
		
		return categoryProducts;	
		
	}

	public ResultDTO addCategoryProduct(CategoryProductDTO categoryProductDTO, RequestDTO requestDTO) {

		CategoryProduct categoryProduct = new CategoryProduct();

		categoryProduct.setCategoryProductId(categoryProductDTO.getCategoryProductId());


		LocalDate localDate = LocalDate.now();
		ZoneId defaultZoneId = ZoneId.systemDefault();
		Date date = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());

		categoryProduct = categoryProductDao.save(categoryProduct);
		
		ResultDTO result = new ResultDTO();
		return result;
	}
	
	public Page<CategoryProduct> getAllCategoryProducts(Pageable pageable) {
		return categoryProductDao.findAll(pageable);
	}

	public Page<CategoryProduct> getAllCategoryProducts(Specification<CategoryProduct> spec, Pageable pageable) {
		return categoryProductDao.findAll(spec, pageable);
	}

	public ResponseEntity<CategoryProductPageDTO> getCategoryProducts(CategoryProductSearchDTO categoryProductSearchDTO) {
	
			Integer categoryProductId = categoryProductSearchDTO.getCategoryProductId(); 
 			String sortBy = categoryProductSearchDTO.getSortBy();
			String sortOrder = categoryProductSearchDTO.getSortOrder();
			String searchQuery = categoryProductSearchDTO.getSearchQuery();
			Integer page = categoryProductSearchDTO.getPage();
			Integer size = categoryProductSearchDTO.getSize();

	        Specification<CategoryProduct> spec = Specification.where(null);

			spec = ControllerUtils.andIfNecessary(spec, categoryProductId, "categoryProductId"); 
			

		if (searchQuery != null && !searchQuery.isEmpty()) {
			spec = spec.and((root, query, cb) -> cb.or(

		));}
		
		Sort sort = Sort.unsorted();
		if (sortBy != null && !sortBy.isEmpty() && sortOrder != null && !sortOrder.isEmpty()) {
			if (sortOrder.equalsIgnoreCase("asc")) {
				sort = Sort.by(sortBy).ascending();
			} else if (sortOrder.equalsIgnoreCase("desc")) {
				sort = Sort.by(sortBy).descending();
			}
		}
		Pageable pageable = PageRequest.of(page, size, sort);

		Page<CategoryProduct> categoryProducts = this.getAllCategoryProducts(spec, pageable);
		
		//System.out.println(String.valueOf(categoryProducts.getTotalElements()) + " total ${classNamelPlural}, viewing page X of " + String.valueOf(categoryProducts.getTotalPages()));
		
		List<CategoryProduct> categoryProductsList = categoryProducts.getContent();
		
		CategoryProductConvertCriteriaDTO convertCriteria = new CategoryProductConvertCriteriaDTO();
		List<CategoryProductDTO> categoryProductDTOs = this.convertCategoryProductsToCategoryProductDTOs(categoryProductsList,convertCriteria);
		
		CategoryProductPageDTO categoryProductPageDTO = new CategoryProductPageDTO();
		categoryProductPageDTO.setCategoryProducts(categoryProductDTOs);
		categoryProductPageDTO.setTotalElements(categoryProducts.getTotalElements());
		return ResponseEntity.ok(categoryProductPageDTO);
	}

	public List<CategoryProductDTO> convertCategoryProductsToCategoryProductDTOs(List<CategoryProduct> categoryProducts, CategoryProductConvertCriteriaDTO convertCriteria) {
		
		List<CategoryProductDTO> categoryProductDTOs = new ArrayList<CategoryProductDTO>();
		
		for (CategoryProduct categoryProduct : categoryProducts) {
			categoryProductDTOs.add(convertCategoryProductToCategoryProductDTO(categoryProduct,convertCriteria));
		}
		
		return categoryProductDTOs;

	}
	
	public CategoryProductDTO convertCategoryProductToCategoryProductDTO(CategoryProduct categoryProduct, CategoryProductConvertCriteriaDTO convertCriteria) {
		
		CategoryProductDTO categoryProductDTO = new CategoryProductDTO();
		
		categoryProductDTO.setCategoryProductId(categoryProduct.getCategoryProductId());

	

		
		return categoryProductDTO;
	}

	public ResultDTO updateCategoryProduct(CategoryProductDTO categoryProductDTO, RequestDTO requestDTO) {
		
		CategoryProduct categoryProduct = categoryProductDao.getById(categoryProductDTO.getCategoryProductId());

		categoryProduct.setCategoryProductId(ControllerUtils.setValue(categoryProduct.getCategoryProductId(), categoryProductDTO.getCategoryProductId()));



        categoryProduct = categoryProductDao.save(categoryProduct);
		
		ResultDTO result = new ResultDTO();
		return result;
	}

	public CategoryProductDTO getCategoryProductDTOById(Integer categoryProductId) {
	
		CategoryProduct categoryProduct = categoryProductDao.getById(categoryProductId);
			
		
		CategoryProductConvertCriteriaDTO convertCriteria = new CategoryProductConvertCriteriaDTO();
		return(this.convertCategoryProductToCategoryProductDTO(categoryProduct,convertCriteria));
	}







}
