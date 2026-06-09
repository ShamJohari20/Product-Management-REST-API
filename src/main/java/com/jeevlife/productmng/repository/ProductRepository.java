package com.jeevlife.productmng.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jeevlife.productmng.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}