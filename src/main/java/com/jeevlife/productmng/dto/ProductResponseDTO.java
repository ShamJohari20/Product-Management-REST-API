package com.jeevlife.productmng.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductResponseDTO {

	private Long productId;

	private String productName;

	private String productDescription;

	private Double productPrice;

	private Integer productQuantity;
}