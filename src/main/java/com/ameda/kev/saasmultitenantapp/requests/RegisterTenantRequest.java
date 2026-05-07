package com.ameda.kev.saasmultitenantapp.requests;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RegisterTenantRequest {

    @NotBlank(message = "Company Name should not be empty")
    private String companyName;
    @NotBlank(message = "Company Code should not be empty")
    private String companyCode;
    @NotBlank(message = "Email should not be empty")
    private String email;
    @NotBlank(message = "Admin Full Name should not be empty")
    private String adminFullName;
    @NotBlank(message = "Admin email should not be empty")
    private String adminEmail;
    @NotBlank(message = "Admin  user name should not be empty")
    private String adminUsername;
    @NotBlank(message = "Admin Password should not be empty")
    private String adminPassword;
}
