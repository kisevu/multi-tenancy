package com.ameda.kev.saasmultitenantapp.controller;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.requests.CategoryRequest;
import com.ameda.kev.saasmultitenantapp.responses.CategoryCreatedResponse;
import com.ameda.kev.saasmultitenantapp.responses.CategoryResponse;
import com.ameda.kev.saasmultitenantapp.services.category.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Author: kev.Ameda
 */
@RestController
@RequestMapping("/api/v1/categories")
@RequiredArgsConstructor
@Slf4j
public class CategoryResource {

    private final CategoryService categoryService;

    @PostMapping
    public ResponseEntity<CategoryCreatedResponse> createCategory(@Valid @RequestBody final CategoryRequest request){
        this.categoryService.create(request);
        return new ResponseEntity<>(
                CategoryCreatedResponse.builder()
                        .createdTime(LocalDateTime.now())
                        .message("Category Created Successfully")
                        .description(request.getName() +" has been created successfully")
                        .build(),
                        HttpStatus.CREATED);
    }

    @PutMapping("/{category-id}")
    public ResponseEntity<Void> updateCategory(@Valid @RequestBody final CategoryRequest request,
                                           @PathVariable("category-id") final String id){
        this.categoryService.update(id,request);
        return ResponseEntity.ok().build();
    }

    @GetMapping("{category-id}")
    public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable("category-id") final String id){
        return ResponseEntity.ok(this.categoryService.findById(id));
    }

    @DeleteMapping("/{category-id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable("category-id") final String id ){
        this.categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<PageResponse<CategoryResponse>> findAllCategories(
            @RequestParam(name = "page", defaultValue = "0")
            final int page,
            @RequestParam(name = "size", defaultValue = "10")
            final int size
    ) {
        return ResponseEntity.ok(this.categoryService.findAll(page, size));
    }


}
