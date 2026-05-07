package com.ameda.kev.saasmultitenantapp.auth.requests;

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
public class LoginRequest {

    @NotBlank(message = "Username should not be empty")
    private String username;
    @NotBlank(message = "Password should not be empty")
    private String password;
}

