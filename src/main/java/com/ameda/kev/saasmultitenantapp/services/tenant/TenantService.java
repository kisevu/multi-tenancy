package com.ameda.kev.saasmultitenantapp.services.tenant;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.requests.RegisterTenantRequest;
import com.ameda.kev.saasmultitenantapp.responses.TenantResponse;

/**
 * Author: kev.Ameda
 */
public interface TenantService {

    void registerTenant(final RegisterTenantRequest registerTenantRequest);

    void approveTenant(final String tenantId);

    void activateTenant(final String tenantId);

    void deactivateTenant(final String tenantId);

    void suspendTenant(final  String tenantId);

    PageResponse<TenantResponse> findAll(final int page, final int size);
}
