package com.ameda.kev.saasmultitenantapp.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

/**
 * Author: kev.Ameda
 */
//@Aspect
//@Component
public class TenantHibernateFilter {

    /**
    *  What this Filter does, is intercepting each and every request to ensure the tenant-id
     *   is available
    * */
    @PersistenceContext
    private EntityManager entityManager;


    /**
    *  Extract tenant id from request, and save it in the tenant context and this
     *  aspect should be executed when @Before any request,
     *  on any class inside com.ameda.kev.saasmultitenantapp.services.impl.* package,
     *  any method inside the above package class,
     *  with any parameters
     *  or ends with services
    * */
    @Before("execution(* com.ameda.kev.saasmultitenantapp.services.*.*(..))")
    public void activateFilter(){
        final String tenantId = TenantContext.getCurrentTenant();
        if (tenantId !=null ){
            // getting the session for one specific transaction is meant for the below functionality
            // This means we should add the @Transactional for every service method or Service wide class for the
            // tenant id to be injected.
            final Session session = entityManager.unwrap(Session.class);
            //activate filter to inject tenant id
            session.enableFilter("tenantFilter")
                    .setParameter("tenantId",tenantId);
        }
    }

}
