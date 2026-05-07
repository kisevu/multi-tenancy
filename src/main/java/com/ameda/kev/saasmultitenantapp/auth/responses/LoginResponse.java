package com.ameda.kev.saasmultitenantapp.auth.responses;

import lombok.*;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginResponse {

    private String accessToken;
    private String tokenType;
}
