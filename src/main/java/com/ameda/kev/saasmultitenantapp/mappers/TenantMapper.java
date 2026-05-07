package com.ameda.kev.saasmultitenantapp.mappers;

import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import com.ameda.kev.saasmultitenantapp.requests.RegisterTenantRequest;
import com.ameda.kev.saasmultitenantapp.responses.TenantResponse;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Author: kev.Ameda
 */
@Component
public class TenantMapper {


    public Tenant toTenant(final RegisterTenantRequest registerTenantRequest){
        return Tenant.builder()
                .companyCode(registerTenantRequest.getCompanyCode())
                .companyName(registerTenantRequest.getCompanyName())
                .createdAt(LocalDateTime.now())
                .email(registerTenantRequest.getEmail())
                .adminFullName(registerTenantRequest.getAdminFullName())
                .adminEmail(registerTenantRequest.getAdminEmail())
                .adminUsername(registerTenantRequest.getAdminUsername())
                .deleted(false)
                .build();
    }


    public TenantResponse toTenantResponse(final Tenant tenant){
        return TenantResponse.builder()
                .tenantId(tenant.getId())
                .companyCode(tenant.getCompanyCode())
                .companyName(tenant.getCompanyName())
                .createdAt(tenant.getCreatedAt())
                .email(tenant.getEmail())
                .adminEmail(tenant.getAdminEmail())
                .adminFullName(tenant.getAdminFullName())
                .adminUsername(tenant.getAdminUsername())
                .status(tenant.getStatus())
                .build();
    }
}
