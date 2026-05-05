package com.ameda.kev.saasmultitenantapp.mappers;

import com.ameda.kev.saasmultitenantapp.entities.Category;
import com.ameda.kev.saasmultitenantapp.requests.CategoryRequest;
import com.ameda.kev.saasmultitenantapp.responses.CategoryResponse;
import org.springframework.stereotype.Component;

/**
 * Author: kev.Ameda
 */
@Component
public class CategoryMapper {

    public Category toCategory(final CategoryRequest request){
        return Category.builder()
                .name(request.getName())
                .description(request.getDescription())
                .deleted(false)
                .build();
    }

    public CategoryResponse toResponse(final Category category){
        return CategoryResponse.builder()
                .id(category.getId())
                .name(category.getName())
                .description(category.getDescription())
                .build();
    }
}
