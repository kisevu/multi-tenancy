package com.ameda.kev.saasmultitenantapp.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

/**
 * Author: kev.Ameda
 */
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class ProductRequest {

    @NotBlank(message = "Product Name should not be empty")
    @Size( min = 3, max = 255, message = "Product name should be between 3 and 255 characters")
    private String name;
    @NotBlank(message = "Product reference should not be empty")
    @Size( min = 3, max = 255, message = "Product reference should be between 3 and 255 characters")
    private String reference;
    private String description;
    @Positive(message = "Price should be a positive number")
    private BigDecimal price;
    @Positive(message = "Alert threshold should be a positive number")
    private Integer alertThreshold;
    @NotBlank(message = "Category ID should not be empty")
    private String categoryId;

}
