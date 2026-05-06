package com.ameda.kev.saasmultitenantapp.repository;

import com.ameda.kev.saasmultitenantapp.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Repository
public interface ProductRepository extends JpaRepository<Product,String> {

   Optional<Product>findByReferenceIgnoreCase(String reference);
}
