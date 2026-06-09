package com.jeevlife.productmng.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jeevlife.productmng.dto.ProductRequestDTO;
import com.jeevlife.productmng.dto.ProductResponseDTO;
import com.jeevlife.productmng.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController  
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

	private final ProductService service;

	@PostMapping("/add")
	public ResponseEntity<ProductResponseDTO> createProduct(@Validated @RequestBody ProductRequestDTO dto) {

		return new ResponseEntity<>(service.createProduct(dto), HttpStatus.CREATED);
	}

	@GetMapping("/get/{id}")
	public ResponseEntity<ProductResponseDTO> getProduct(@PathVariable Long id) {

		return ResponseEntity.ok(service.getProductById(id));
	}

	@GetMapping("/getall")
	public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {

		return ResponseEntity.ok(service.getAllProducts());
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<ProductResponseDTO> updateProduct(@PathVariable Long id, @RequestBody ProductRequestDTO dto) {

		return ResponseEntity.ok(service.updateProduct(id, dto));
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<String> deleteProduct(@PathVariable Long id) {

		service.deleteProduct(id);

		return ResponseEntity.ok("Product Deleted Successfully");
	}
}