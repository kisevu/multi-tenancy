package com.ameda.kev.saasmultitenantapp.repository;

import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Author: kev.Ameda
 */
@Repository
public interface TenantRepository extends JpaRepository<Tenant,String> {

    boolean existsByEmail(String email);

    boolean existsByCompanyCode(String companyCode);
}
