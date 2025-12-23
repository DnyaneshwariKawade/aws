package com.springrds.spring_rds_demo.repository;

import com.springrds.spring_rds_demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepo extends JpaRepository<Product, Long> {
}
