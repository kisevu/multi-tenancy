package com.ameda.kev.saasmultitenantapp.requests;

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

    private String name;
    private String reference;
    private String description;
    private BigDecimal price;
    private Integer alertThreshold;
    private String categoryId;

}
