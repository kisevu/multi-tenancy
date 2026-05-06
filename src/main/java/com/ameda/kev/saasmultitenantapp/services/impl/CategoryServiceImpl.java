package com.ameda.kev.saasmultitenantapp.services.impl;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.entities.Category;
import com.ameda.kev.saasmultitenantapp.entities.Product;
import com.ameda.kev.saasmultitenantapp.exceptions.CategoryCreationNotAllowedException;
import com.ameda.kev.saasmultitenantapp.exceptions.CategoryNotFoundException;
import com.ameda.kev.saasmultitenantapp.mappers.CategoryMapper;
import com.ameda.kev.saasmultitenantapp.repository.CategoryRepository;
import com.ameda.kev.saasmultitenantapp.requests.CategoryRequest;
import com.ameda.kev.saasmultitenantapp.responses.CategoryResponse;
import com.ameda.kev.saasmultitenantapp.responses.ProductResponse;
import com.ameda.kev.saasmultitenantapp.services.category.CategoryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Service
@Slf4j
@Transactional
public class CategoryServiceImpl  implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper mapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper mapper) {
        this.categoryRepository = categoryRepository;
        this.mapper = mapper;
    }

    @Override
    public void create(CategoryRequest request) {
        checkIfCategoryExistsByName(request.getName());
        final Category category = mapper.toCategory(request);
        this.categoryRepository.save(category);
    }

    @Override
    public void update(String id, CategoryRequest request) {
        final Optional<Category> category = this.categoryRepository.findById(id);
        if (category.isEmpty()){
            log.debug(" Category not found.");
            throw new CategoryNotFoundException("Category could not be found.");
        }

        final Category category1 =  category.get();

        if (!category1.getName().equalsIgnoreCase(request.getName())){
            checkIfCategoryExistsByName(request.getName());
        }

        final Category updatedCategory = mapper.toCategory(request);
        updatedCategory.setId(id);
        this.categoryRepository.save(updatedCategory);
    }

    @Override
    public CategoryResponse findById(String id) {
        return this.categoryRepository.findById(id)
                .map(this.mapper::toResponse)
                .orElseThrow( () -> new CategoryNotFoundException("Category could not be found."));
    }

    @Override
    public void delete(String id) {
        final  Category category = this.categoryRepository.findById(id)
                .orElseThrow(() -> new CategoryNotFoundException("Category could not be found."));
        this.categoryRepository.delete(category);
    }



    @Override
    public PageResponse<CategoryResponse> findAll(int page, int size) {
        final PageRequest pageRequest = PageRequest.of(page,size);
        final Page<Category> products = this.categoryRepository.findAll(pageRequest);
        Page<CategoryResponse> productResponses = products.map(this.mapper::toResponse);
        return PageResponse.of(productResponses);

    }


    private void checkIfCategoryExistsByName(final String name){
        final Optional<Category> category = this.categoryRepository.findByNameIgnoreCase(name);
        if (category.isPresent()){
            log.debug(" Category already exists.");
            throw new CategoryCreationNotAllowedException(" Category already exists.",
                    new CategoryCreationNotAllowedException("Duplicate category name"));
        }

    }
}
