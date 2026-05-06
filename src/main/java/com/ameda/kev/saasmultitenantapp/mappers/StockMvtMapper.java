package com.ameda.kev.saasmultitenantapp.mappers;

import com.ameda.kev.saasmultitenantapp.entities.StockMvt;
import com.ameda.kev.saasmultitenantapp.requests.StockMvtRequest;
import com.ameda.kev.saasmultitenantapp.responses.StockMvtResponse;
import org.springframework.stereotype.Component;

/**
 * Author: kev.Ameda
 */
@Component
public class StockMvtMapper {


    public StockMvt toStockMvt(StockMvtRequest request){
        return StockMvt.builder()
                .typeMvt(request.getTypeMvt())
                .quantity(request.getQuantity())
                .dateMvt(request.getDateMvt())
                .comment(request.getComment())
                .build();
    }

    public StockMvtResponse toResponse(StockMvt stockMvt){
        return StockMvtResponse.builder()
                .typeMvt(stockMvt.getTypeMvt())
                .quantity(stockMvt.getQuantity())
                .dateMvt(stockMvt.getDateMvt())
                .comment(stockMvt.getComment())
                .build();
    }
}
