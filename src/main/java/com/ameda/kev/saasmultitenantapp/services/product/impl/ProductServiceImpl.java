package com.ameda.kev.saasmultitenantapp.services.product.impl;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.entities.Category;
import com.ameda.kev.saasmultitenantapp.entities.Product;
import com.ameda.kev.saasmultitenantapp.exceptions.CategoryCreationNotAllowedException;
import com.ameda.kev.saasmultitenantapp.exceptions.CategoryNotFoundException;
import com.ameda.kev.saasmultitenantapp.mappers.ProductMapper;
import com.ameda.kev.saasmultitenantapp.repository.CategoryRepository;
import com.ameda.kev.saasmultitenantapp.repository.ProductRepository;
import com.ameda.kev.saasmultitenantapp.requests.ProductRequest;
import com.ameda.kev.saasmultitenantapp.responses.ProductResponse;
import com.ameda.kev.saasmultitenantapp.services.product.ProductService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository,
                              ProductMapper productMapper,
                              CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.productMapper = productMapper;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void create(final ProductRequest request) {
        checkIfProductExistsByReference(request.getReference());

        checkIfCategoryExistById(request.getCategoryId());

        final Product product = this.productMapper.toProduct(request);
        this.productRepository.save(product);

    }

    @Override
    public void update(final String id, final ProductRequest request) {
      final Optional<Product> productExists = this.productRepository.findById(id);
      if (productExists.isEmpty()){
          log.debug(" Product does not exist.");
          throw new EntityNotFoundException("Product does not exist.");
      }

      checkIfProductExistsByReference(request.getReference());

      checkIfCategoryExistById(request.getCategoryId());

      final Product  productToUpdate = this.productMapper.toProduct(request);

      productToUpdate.setId(id);
      this.productRepository.save(productToUpdate);
    }

    @Override
    public PageResponse<ProductResponse> findAll(int page, int size) {
        final PageRequest pageRequest = PageRequest.of(page,size);
        final Page<Product> products = this.productRepository.findAll(pageRequest);
        Page<ProductResponse> productResponses = products.map(this.productMapper::toResponse);
        return PageResponse.of(productResponses);

    }

    @Override
    public ProductResponse findById(String id) {
        return this.productRepository.findById(id)
                .map(this.productMapper::toResponse)
                .orElseThrow(()-> new EntityNotFoundException("Product does not exist."));
    }

    @Override
    public void delete(String id) {
        final  Product product = this.productRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Product does not exist."));
        this.productRepository.delete(product);
    }

    private void checkIfProductExistsByReference(final String reference){
        final Optional<Product> product = this.productRepository.findByReferenceIgnoreCase(reference);
        if (product.isPresent()){
            log.debug(" Product already exists.");
            throw new RuntimeException("Product already exists");
        }

    }


    private void checkIfCategoryExistById(final String categoryId) {
        final Optional<Category> category = this.categoryRepository.findById(categoryId);
        if (category.isEmpty()){
            log.debug(" Category does not exist.");
            throw new CategoryNotFoundException(" Category does not exist");
        }
    }
}
