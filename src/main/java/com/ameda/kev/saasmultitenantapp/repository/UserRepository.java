package com.ameda.kev.saasmultitenantapp.repository;

import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import com.ameda.kev.saasmultitenantapp.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Repository
public interface UserRepository extends JpaRepository<User,String> {

    boolean existsByEmail(String email);
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);

    @Query("SELECT u FROM User u WHERE u.id = :id AND u.deleted=false")
   Optional <User> findByIdAndRoleNotDeleted(String id);

    List<User> tenant(Tenant tenant);


    @Query("SELECT u FROM User u WHERE u.tenant.id = :tenantId AND u.deleted = false")
    Page<User> findAllByTenantId(@Param("tenantId") String tenantId, Pageable pageable);
}
