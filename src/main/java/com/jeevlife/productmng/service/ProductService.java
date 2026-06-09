package com.jeevlife.productmng.service;

import java.util.List;

import com.jeevlife.productmng.dto.ProductRequestDTO;
import com.jeevlife.productmng.dto.ProductResponseDTO;

public interface ProductService {

	ProductResponseDTO createProduct(ProductRequestDTO dto);

	ProductResponseDTO getProductById(Long id);

	List<ProductResponseDTO> getAllProducts();

	ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);

	void deleteProduct(Long id);
}