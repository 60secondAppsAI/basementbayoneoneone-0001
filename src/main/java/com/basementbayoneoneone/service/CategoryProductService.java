package com.basementbayoneoneone.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import com.basementbayoneoneone.domain.CategoryProduct;
import com.basementbayoneoneone.dto.CategoryProductDTO;
import com.basementbayoneoneone.dto.CategoryProductSearchDTO;
import com.basementbayoneoneone.dto.CategoryProductPageDTO;
import com.basementbayoneoneone.dto.CategoryProductConvertCriteriaDTO;
import com.basementbayoneoneone.service.GenericService;
import com.basementbayoneoneone.dto.common.RequestDTO;
import com.basementbayoneoneone.dto.common.ResultDTO;
import java.util.List;
import java.util.Optional;





public interface CategoryProductService extends GenericService<CategoryProduct, Integer> {

	List<CategoryProduct> findAll();

	ResultDTO addCategoryProduct(CategoryProductDTO categoryProductDTO, RequestDTO requestDTO);

	ResultDTO updateCategoryProduct(CategoryProductDTO categoryProductDTO, RequestDTO requestDTO);

    Page<CategoryProduct> getAllCategoryProducts(Pageable pageable);

    Page<CategoryProduct> getAllCategoryProducts(Specification<CategoryProduct> spec, Pageable pageable);

	ResponseEntity<CategoryProductPageDTO> getCategoryProducts(CategoryProductSearchDTO categoryProductSearchDTO);
	
	List<CategoryProductDTO> convertCategoryProductsToCategoryProductDTOs(List<CategoryProduct> categoryProducts, CategoryProductConvertCriteriaDTO convertCriteria);

	CategoryProductDTO getCategoryProductDTOById(Integer categoryProductId);







}





