package com.jeevlife.productmng.dto;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProductRequestDTO {

    @NotBlank(message = "Product Name is required")
    private String productName;

    @NotBlank(message = "Description is required")
    private String productDescription;

    @Positive(message = "Price must be positive")
    private Double productPrice;

    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer productQuantity;
}