package com.ameda.kev.saasmultitenantapp.mappers;

import com.ameda.kev.saasmultitenantapp.entities.Category;
import com.ameda.kev.saasmultitenantapp.entities.Product;
import com.ameda.kev.saasmultitenantapp.requests.ProductRequest;
import com.ameda.kev.saasmultitenantapp.responses.ProductResponse;
import org.springframework.stereotype.Component;

/**
 * Author: kev.Ameda
 */
@Component
public class ProductMapper {

    public Product toProduct(final ProductRequest request ){
        return Product.builder()
                .name(request.getName())
                .reference(request.getReference())
                .description(request.getDescription())
                .price(request.getPrice())
                .alertThreshold(request.getAlertThreshold())
                .category(Category.builder()
                        .id(request.getCategoryId())
                        .build())
                .build();
    }

    public ProductResponse toResponse(final Product product){
        return ProductResponse.builder()
                .name(product.getName())
                .reference(product.getReference())
                .description(product.getDescription())
                .price(product.getPrice())
                .alertThreshold(product.getAlertThreshold())
                .categoryName(product.getCategory().getName())
                .build();
    }
}
