package com.ameda.kev.saasmultitenantapp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.AuditorAware;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.Optional;

/**
 * Author: kev.Ameda
 */
@Configuration
public class JpaAuditingConfig {


    @Bean
    public AuditorAware<String> auditorProvider(){
        return new AuditorAwareImpl();
    }


    public static class AuditorAwareImpl implements AuditorAware<String>{

        @Override
        public Optional<String> getCurrentAuditor() {
            final Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || authentication.getPrincipal().equals("anonymousUser")){
                return Optional.empty();
            }
            if (authentication.getPrincipal() !=null ){
                return Optional.of((String) authentication.getPrincipal()); //user id in this context
            }
            return Optional.empty();
        }
    }
}
