package com.ameda.kev.saasmultitenantapp.mappers;

import com.ameda.kev.saasmultitenantapp.entities.User;
import com.ameda.kev.saasmultitenantapp.requests.UserRequest;
import com.ameda.kev.saasmultitenantapp.responses.UserResponse;
import org.springframework.stereotype.Component;

/**
 * Author: kev.Ameda
 */
@Component
public class UserMapper {


    public User toUser(final UserRequest userRequest){
        return User.builder()
                .username(userRequest.getUsername())
                .email(userRequest.getEmail())
                .password(userRequest.getPassword())
                .role(userRequest.getRole())
                .firstName(userRequest.getFirstName())
                .lastName(userRequest.getLastName())
                .build();
    }


    public UserResponse toUserResponse(final User user){
        return UserResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .role(user.getRole())
                .firstName(user.getFirstName())
                .lastName(user.getLastName())
                .username(user.getUsername())
                .build();
    }

}
