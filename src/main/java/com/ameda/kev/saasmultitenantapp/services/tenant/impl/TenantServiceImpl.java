package com.ameda.kev.saasmultitenantapp.services.tenant.impl;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import com.ameda.kev.saasmultitenantapp.entities.TenantStatus;
import com.ameda.kev.saasmultitenantapp.entities.User;
import com.ameda.kev.saasmultitenantapp.entities.UserRole;
import com.ameda.kev.saasmultitenantapp.mappers.TenantMapper;
import com.ameda.kev.saasmultitenantapp.repository.TenantRepository;
import com.ameda.kev.saasmultitenantapp.repository.UserRepository;
import com.ameda.kev.saasmultitenantapp.requests.RegisterTenantRequest;
import com.ameda.kev.saasmultitenantapp.responses.TenantResponse;
import com.ameda.kev.saasmultitenantapp.services.ProvisioningService;
import com.ameda.kev.saasmultitenantapp.services.tenant.TenantService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static org.hibernate.Hibernate.map;

/**
 * Author: kev.Ameda
 */

@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class TenantServiceImpl implements TenantService {

    private final TenantRepository tenantRepository;
    private final TenantMapper tenantMapper;
    private final PasswordEncoder passwordEncoder;
    private final UserRepository userRepository;
    private final ProvisioningService provisioningService;


    @Override
    public void registerTenant(RegisterTenantRequest registerTenantRequest) {
        //check if tenant exists by company code
        if (this.tenantRepository.existsByCompanyCode(registerTenantRequest.getCompanyCode())){
            throw new RuntimeException("Tenant already exists.");
        }

        //check if email already exists
        if (tenantRepository.existsByEmail(registerTenantRequest.getEmail())){
            throw new RuntimeException(" tenant email already exists.");
        }

        //create tenant entity
        final Tenant tenant = this.tenantMapper.toTenant(registerTenantRequest);
        tenant.setAdminPassword(this.passwordEncoder.encode(registerTenantRequest.getAdminPassword()));
        tenant.setStatus(TenantStatus.PENDING);
        this.tenantRepository.save(tenant);
    }

    @Override
    public void approveTenant(String tenantId) {
        //here is where the tenant is to be set, and resources like the schema to be provisioned.
        // check  if tenant exists
        final Tenant tenant = this.tenantRepository.findById(tenantId)
                .orElseThrow(()-> new RuntimeException("Tenant does not exist."));
        tenant.setStatus(TenantStatus.ACTIVE);
        this.tenantRepository.save(tenant);

        try{
            //provision the schema for the tenant
            this.provisioningService.provisionTenant(tenant);
            // create the admin user for that tenant
            //here we are trying to provision a user.
            createAdminUser(tenant);
        }catch (final Exception ex){
            //if something happens then we need to rollback the changes.
            rollbackTenantStatus(tenant);
        }
    }


    @Override
    public void activateTenant(final String tenantId) {
        final Tenant tenant = this.tenantRepository.findById(tenantId)
                .orElseThrow(()-> new RuntimeException("Tenant does not exist"));

        if (tenant.getStatus() != TenantStatus.PENDING){
            throw new RuntimeException(" Tenant is not in the pending status");
        }

        tenant.setStatus(TenantStatus.ACTIVE);
        this.tenantRepository.save(tenant);
    }

    @Override
    public void deactivateTenant(String tenantId) {
        final Tenant tenant = this.tenantRepository.findById(tenantId)
                .orElseThrow(()-> new RuntimeException("Tenant does not exist"));

        if (tenant.getStatus() != TenantStatus.ACTIVE){
            throw new RuntimeException(" Tenant is not in the pending status");
        }

        tenant.setStatus(TenantStatus.INACTIVE);
        this.tenantRepository.save(tenant);
    }

    @Override
    public void suspendTenant(final String tenantId) {
        final Tenant tenant = this.tenantRepository.findById(tenantId)
                .orElseThrow(()-> new RuntimeException("Tenant does not exist"));

        if (tenant.getStatus() != TenantStatus.ACTIVE){
            throw new RuntimeException(" Tenant is not in the pending status");
        }

        tenant.setStatus(TenantStatus.SUSPENDED);
        this.tenantRepository.save(tenant);
    }

    @Override
    public PageResponse<TenantResponse> findAll(final int page, final int size) {
        final PageRequest pageRequest = PageRequest.of(page,size);
        final Page<Tenant> tenants = this.tenantRepository.findAll(pageRequest);
        final Page<TenantResponse>  tenantResponses = tenants.map(this.tenantMapper::toTenantResponse);
        return PageResponse.of(tenantResponses);
    }

    private void createAdminUser(final Tenant tenant) {
        //check if the user already exists
        if (this.userRepository.existsByUsername(tenant.getAdminUsername())){
            throw new RuntimeException("user already exists.");
        }

        final User adminUser = User.builder()
                .username(tenant.getAdminUsername())
                .email(tenant.getAdminEmail())
                .firstName(extractFirstName(tenant.getAdminFullName()))
                .lastName(extractLastName(tenant.getAdminFullName()))
                .password(tenant.getAdminPassword())
                .role(UserRole.ROLE_COMPANY_ADMIN)
                .tenant(tenant)
                .deleted(false)
                .build();

        this.userRepository.save(adminUser);
        log.info("Admin user created successfully.");
    }

    private String extractFirstName(final String adminFullName) {
        return adminFullName.split(" ")[0];
    }

    private String extractLastName(final String adminFullName) {
        return adminFullName.split(" ").length > 1 ? adminFullName.split(" ")[1]:adminFullName;
    }
    private void rollbackTenantStatus(final Tenant tenant) {
        tenant.setStatus(TenantStatus.PENDING);
        this.tenantRepository.save(tenant);
    }
}
