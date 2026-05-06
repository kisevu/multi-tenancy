package com.ameda.kev.saasmultitenantapp.controller;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.requests.ProductRequest;
import com.ameda.kev.saasmultitenantapp.responses.ProductResponse;
import com.ameda.kev.saasmultitenantapp.services.product.ProductService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Author: kev.Ameda
 */
@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/products")
@Tag(name="Product", description = "Product API")
public class ProductResource {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<Void> createProduct(
            @RequestBody
            @Valid
            final ProductRequest productRequest){
        this.productService.create(productRequest);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{product-id}")
    public ResponseEntity<Void> updateProduct(
            @PathVariable("product-id")
            @NotNull(message = "Product ID cannot be null")
            final String id,
            @RequestBody
            @Valid
            final ProductRequest productRequest
    ){
        this.productService.update(id,productRequest);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{product-id}")
    public ResponseEntity<ProductResponse> findProductById(
            @PathVariable("product-id")
            @NotNull(message = "Product ID cannot be null")
            final String id
    ) {
        return ResponseEntity.ok(this.productService.findById(id));
    }

    @GetMapping
    public ResponseEntity<PageResponse<ProductResponse>> findAllProducts(
            @RequestParam(name = "page", defaultValue = "0")
            final int page,
            @RequestParam(name = "size", defaultValue = "10")
            final int size
    )  {
        return ResponseEntity.ok(this.productService.findAll(page, size));
    }

    @DeleteMapping("/{product-id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable("product-id")
            @NotNull(message = "Product ID cannot be null")
            final String id
    ) {
        this.productService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
