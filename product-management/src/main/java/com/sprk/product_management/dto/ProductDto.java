package com.sprk.product_management.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ProductDto {

    private Long id;

    @NotBlank(message = "Name cannot be Blank")
    private String name;

    private String description;

    @NotNull(message = "Price is Required")
    @Positive(message = "Price should be greater than 0")
    private Double price;

    @NotNull(message = "Stock Quantity is required")
    @PositiveOrZero(message = "Stock Quantity cannot be Negative")
    private Integer stockQuantity;

    private String createdBy;

    private LocalDateTime createdAt;

    private String updatedBy;

    private LocalDateTime updatedAt;

}
