package com.ameda.kev.saasmultitenantapp.responses;

import lombok.*;

import java.math.BigDecimal;

/**
 * Author: kev.Ameda
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ProductResponse {
    private String id;
    private String name;
    private String reference;
    private String description;
    private BigDecimal price;
    private Integer alertThreshold;
    private String categoryName;
    private int availableQuantity;
}
