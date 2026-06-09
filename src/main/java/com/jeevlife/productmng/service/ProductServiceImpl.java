package com.jeevlife.productmng.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.jeevlife.productmng.dto.ProductRequestDTO;
import com.jeevlife.productmng.dto.ProductResponseDTO;
import com.jeevlife.productmng.entity.Product;
import com.jeevlife.productmng.exception.ProductNotFoundException;
import com.jeevlife.productmng.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    @Override
    public ProductResponseDTO createProduct(ProductRequestDTO dto) {

        Product product = Product.builder()
                .productName(dto.getProductName())
                .productDescription(dto.getProductDescription())
                .productPrice(dto.getProductPrice())
                .productQuantity(dto.getProductQuantity())
                .build();

        Product saved = repository.save(product);

        return mapToResponse(saved);
    }

    @Override
    public ProductResponseDTO getProductById(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found"));

        return mapToResponse(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {

        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponseDTO updateProduct(
            Long id,
            ProductRequestDTO dto) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found"));

        product.setProductName(dto.getProductName());
        product.setProductDescription(dto.getProductDescription());
        product.setProductPrice(dto.getProductPrice());
        product.setProductQuantity(dto.getProductQuantity());

        return mapToResponse(
                repository.save(product));
    }

    @Override
    public void deleteProduct(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found"));

        repository.delete(product);
    }

    private ProductResponseDTO mapToResponse(Product product) {

        return ProductResponseDTO.builder()
                .productId(product.getProductId())
                .productName(product.getProductName())
                .productDescription(product.getProductDescription())
                .productPrice(product.getProductPrice())
                .productQuantity(product.getProductQuantity())
                .build();
    }
}