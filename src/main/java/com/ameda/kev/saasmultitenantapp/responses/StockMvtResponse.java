package com.ameda.kev.saasmultitenantapp.responses;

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
public class StockMvtResponse {
    private String id;
    private TypeMvt typeMvt;
    private Integer quantity;
    private LocalDate dateMvt;
    private String comment;
}
