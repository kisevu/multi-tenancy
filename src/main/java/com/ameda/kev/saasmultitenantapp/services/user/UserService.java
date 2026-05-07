package com.ameda.kev.saasmultitenantapp.services.user;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.requests.UserRequest;
import com.ameda.kev.saasmultitenantapp.responses.UserResponse;
import org.springframework.security.core.userdetails.UserDetailsService;

/**
 * Author: kev.Ameda
 */
public interface UserService extends UserDetailsService {

    void createUser( final UserRequest userRequest);

    void updateUser(final String id, final UserRequest userRequest);

    void deleteUser(final String id);

    UserResponse getUserById(final String id);

    PageResponse<UserResponse> getAllUsers(final int page,final int size);

    void enableUser(final String id);

    void disableUser(final String id);
}
