package com.ameda.kev.saasmultitenantapp.auth.service;

import com.ameda.kev.saasmultitenantapp.auth.requests.LoginRequest;
import com.ameda.kev.saasmultitenantapp.auth.responses.LoginResponse;

/**
 * Author: kev.Ameda
 */

public interface AuthenticationService {
    LoginResponse login(final LoginRequest request);
}
