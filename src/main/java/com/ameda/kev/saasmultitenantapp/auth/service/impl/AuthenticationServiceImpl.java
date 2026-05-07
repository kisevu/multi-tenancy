package com.ameda.kev.saasmultitenantapp.auth.service.impl;

import com.ameda.kev.saasmultitenantapp.auth.requests.LoginRequest;
import com.ameda.kev.saasmultitenantapp.auth.responses.LoginResponse;
import com.ameda.kev.saasmultitenantapp.auth.service.AuthenticationService;
import com.ameda.kev.saasmultitenantapp.entities.User;
import com.ameda.kev.saasmultitenantapp.security.JwtTokenService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

/**
 * Author: kev.Ameda
 */
@Service
@RequiredArgsConstructor
@Slf4j
public class AuthenticationServiceImpl implements AuthenticationService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenService jwtTokenService;

    @Override
    public LoginResponse login(final LoginRequest request) {
        final Authentication authentication = this.authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        final User user = (User) authentication.getPrincipal();

        final String token = this.jwtTokenService.generateAccessToken(user.getTenantId(),
                user.getId(),
                user.getRole()
                        .name());
        final String tokenType = "Bearer";

        return LoginResponse.builder()
                .accessToken(token)
                .tokenType(tokenType)
                .build();
    }
}
