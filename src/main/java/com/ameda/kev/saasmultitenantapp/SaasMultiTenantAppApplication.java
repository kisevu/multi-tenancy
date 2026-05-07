package com.ameda.kev.saasmultitenantapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing(auditorAwareRef = "auditorProvider")
public class SaasMultiTenantAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(SaasMultiTenantAppApplication.class, args);
    }
}
