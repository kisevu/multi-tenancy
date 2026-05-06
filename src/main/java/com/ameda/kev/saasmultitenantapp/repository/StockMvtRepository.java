package com.ameda.kev.saasmultitenantapp.repository;

import com.ameda.kev.saasmultitenantapp.entities.StockMvt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: kev.Ameda
 */
@Repository
public interface StockMvtRepository extends JpaRepository<StockMvt, String> {
}
