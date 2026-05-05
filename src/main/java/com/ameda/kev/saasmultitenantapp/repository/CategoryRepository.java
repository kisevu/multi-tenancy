package com.ameda.kev.saasmultitenantapp.repository;

import com.ameda.kev.saasmultitenantapp.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Repository
public interface CategoryRepository extends JpaRepository<Category,String> {
    Optional<Category> findByNameIgnoreCase(String name);

}
