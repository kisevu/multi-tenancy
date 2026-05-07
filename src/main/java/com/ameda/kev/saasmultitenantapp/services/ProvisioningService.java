package com.ameda.kev.saasmultitenantapp.services;

import com.ameda.kev.saasmultitenantapp.entities.Tenant;

/**
 * Author: kev.Ameda
 */
public interface ProvisioningService {

    void provisionTenant(final Tenant tenant);
}
