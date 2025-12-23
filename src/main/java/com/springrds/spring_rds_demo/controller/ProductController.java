package com.springrds.spring_rds_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springrds.spring_rds_demo.model.Product;
import com.springrds.spring_rds_demo.repository.ProductRepo;

@RestController
public class ProductController {
	
	@Autowired
	ProductRepo productRepo;
	
	@PostMapping("/save")
	public Product save(@RequestBody Product product) {
		return productRepo.save(product);
		
	}
	
	@GetMapping("/getAll")
	public List<Product> getAll(){
		return productRepo.findAll();
	}
}
