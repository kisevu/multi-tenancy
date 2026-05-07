package com.ameda.kev.saasmultitenantapp.responses;

import com.ameda.kev.saasmultitenantapp.entities.UserRole;
import lombok.*;

/**
 * Author: kev.Ameda
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private String id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private UserRole role;
}
