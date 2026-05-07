package com.ameda.kev.saasmultitenantapp.responses;

import com.ameda.kev.saasmultitenantapp.entities.TenantStatus;
import lombok.*;

import java.time.LocalDateTime;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TenantResponse {
    private String tenantId;
    private String companyName;
    private String companyCode;
    private String email;
    private String adminFullName;
    private String adminEmail;
    private String adminUsername;
    private LocalDateTime createdAt;
    private TenantStatus status;

}
