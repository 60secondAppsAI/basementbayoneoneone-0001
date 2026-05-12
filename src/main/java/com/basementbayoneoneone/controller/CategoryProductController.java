package com.basementbayoneoneone.controller;

import java.io.IOException;
import java.text.MessageFormat;
import java.util.List;
import java.util.ArrayList;


import com.basementbayoneoneone.util.Util;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.sql.Timestamp;
import java.util.Date;

import com.basementbayoneoneone.domain.CategoryProduct;
import com.basementbayoneoneone.dto.CategoryProductDTO;
import com.basementbayoneoneone.dto.CategoryProductSearchDTO;
import com.basementbayoneoneone.dto.CategoryProductPageDTO;
import com.basementbayoneoneone.service.CategoryProductService;
import com.basementbayoneoneone.dto.common.RequestDTO;
import com.basementbayoneoneone.dto.common.ResultDTO;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.multipart.MultipartFile;




@CrossOrigin(origins = "*")
@RequestMapping("/categoryProduct")
@RestController
public class CategoryProductController {

	private final static Logger logger = LoggerFactory.getLogger(CategoryProductController.class);

	@Autowired
	CategoryProductService categoryProductService;



	@RequestMapping(value="/", method = RequestMethod.GET)
	public List<CategoryProduct> getAll() {

		List<CategoryProduct> categoryProducts = categoryProductService.findAll();
		
		return categoryProducts;	
	}

	@GetMapping(value = "/{categoryProductId}")
	@ResponseBody
	public CategoryProductDTO getCategoryProduct(@PathVariable Integer categoryProductId) {
		
		return (categoryProductService.getCategoryProductDTOById(categoryProductId));
	}

 	@RequestMapping(value = "/addCategoryProduct", method = RequestMethod.POST)
	public ResponseEntity<?> addCategoryProduct(@RequestBody CategoryProductDTO categoryProductDTO, HttpServletRequest request) {

		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = categoryProductService.addCategoryProduct(categoryProductDTO, requestDTO);
		
		return result.asResponseEntity();
	}

	@GetMapping("/categoryProducts")
	public ResponseEntity<CategoryProductPageDTO> getCategoryProducts(CategoryProductSearchDTO categoryProductSearchDTO) {
 
		return categoryProductService.getCategoryProducts(categoryProductSearchDTO);
	}	

	@RequestMapping(value = "/updateCategoryProduct", method = RequestMethod.POST)
	public ResponseEntity<?> updateCategoryProduct(@RequestBody CategoryProductDTO categoryProductDTO, HttpServletRequest request) {
		RequestDTO requestDTO = new RequestDTO(request);
		ResultDTO result = categoryProductService.updateCategoryProduct(categoryProductDTO, requestDTO);
		
//		if (result.isSuccessful()) {
//		}

		return result.asResponseEntity();
	}



}
