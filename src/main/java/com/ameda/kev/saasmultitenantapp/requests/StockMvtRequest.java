package com.ameda.kev.saasmultitenantapp.requests;

import com.ameda.kev.saasmultitenantapp.entities.TypeMvt;
import lombok.*;

import java.time.LocalDate;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StockMvtRequest {
    private TypeMvt typeMvt;
    private Integer quantity;
    private LocalDate dateMvt;
    private String comment;
    private String productId;
}
