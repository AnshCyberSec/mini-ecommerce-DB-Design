package com.gravity.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ProductDTO {
    @NotBlank(message = "Product name is required")

    @Size(max=100)
    private String name;

    @Min(value = 1, message = "Price must be greater than 0")
    private Double price;
}
