package com.ameda.kev.saasmultitenantapp.services.user.impl;

import com.ameda.kev.saasmultitenantapp.common.PageResponse;
import com.ameda.kev.saasmultitenantapp.config.TenantContext;
import com.ameda.kev.saasmultitenantapp.entities.Tenant;
import com.ameda.kev.saasmultitenantapp.entities.User;
import com.ameda.kev.saasmultitenantapp.entities.UserRole;
import com.ameda.kev.saasmultitenantapp.mappers.UserMapper;
import com.ameda.kev.saasmultitenantapp.repository.UserRepository;
import com.ameda.kev.saasmultitenantapp.requests.UserRequest;
import com.ameda.kev.saasmultitenantapp.responses.UserResponse;
import com.ameda.kev.saasmultitenantapp.services.user.UserService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Author: kev.Ameda
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private final PasswordEncoder passwordEncoder;

    @Override
    public void updateUser(String id, UserRequest userRequest) {
        final String tenantId = TenantContext.getCurrentTenant();
        log.info("Updating user for tenant: {}",tenantId);

        final User user = this.userRepository.findByIdAndRoleNotDeleted(id)
                .orElseThrow(()-> new EntityNotFoundException("user does not exist."));

        //chuck if user belongs to the tenant
        if (!user.getTenantId().equals(tenantId)){
            throw new RuntimeException("User does not belong to the tenant");
        }

        //check if username is being changed and if it is already taken
        if (!user.getUsername().equals(userRequest.getUsername()) && this.userRepository.existsByUsername(userRequest.getUsername())){
            throw new RuntimeException("Username already exists.");
        }
        //check if email sis being changed and if it is already taken

        if(!user.getEmail().equals(userRequest.getEmail()) && this.userRepository.existsByEmail(userRequest.getEmail())){
            throw new RuntimeException(" Email already exists.");
        }

        //validate role (cannot be PLATFORM-ADMIN)
        if (userRequest.getRole() == UserRole.ROLE_PLATFORM_ADMIN){
            throw new RuntimeException("User role cannot be PLATFORM_ADMIN");
        }

        //update user details
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setRole(userRequest.getRole());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        this.userRepository.save(user);
        log.info("User updated successfully.");
    }

    @Override
    public void deleteUser(String id) {
        // soft deletion.
        final String tenantId = TenantContext.getCurrentTenant();
        log.info("Deleting user for tenant: {}",tenantId);

        final User user = this.userRepository.findByIdAndRoleNotDeleted(id)
                .orElseThrow(()-> new RuntimeException("User does not exist."));

        if (!user.getTenantId().equals(tenantId)){
            throw new RuntimeException("User does not belong to the tenant.");
        }

        user.setDeleted(true);
        this.userRepository.save(user);

        log.info("used deleted successfully.");
    }

    @Override
    public UserResponse getUserById(String id) {
        final String tenantId = TenantContext.getCurrentTenant();
        final User user = this.userRepository.findByIdAndRoleNotDeleted(id)
                .orElseThrow(()-> new RuntimeException("User does not exist."));

        //check if user belong to the tenant
        if (!user.getTenantId().equals(tenantId)){
            throw new RuntimeException("User does not belong to the tenant.");
        }
        return this.userMapper.toUserResponse(user);
    }

    @Override
    public PageResponse<UserResponse> getAllUsers(int page, int size) {
        final String tenantId = TenantContext.getCurrentTenant();
        final PageRequest pageRequest = PageRequest.of(page,size);
        final Page<User> users = this.userRepository.findAllByTenantId(tenantId,pageRequest);
        final Page<UserResponse> userResponses = users.map(this.userMapper::toUserResponse);

        return PageResponse.of(userResponses);
    }

    @Override
    public void enableUser(String id) {
        final String tenantId = TenantContext.getCurrentTenant();
        final User user = this.userRepository.findByIdAndRoleNotDeleted(id)
                .orElseThrow(()-> new EntityNotFoundException("User does not exist."));
        //check if user belongs to the tenant
        if (!user.getTenantId().equals(tenantId)){
            throw new RuntimeException(" user does not belong to the tenant.");
        }

        user.setEnabled(true);

        this.userRepository.save(user);

        log.info("User enabled successfully");
    }

    @Override
    public void disableUser(String id) {
        final String tenantId = TenantContext.getCurrentTenant();
        final User user = this.userRepository.findByIdAndRoleNotDeleted(id)
                .orElseThrow(()-> new EntityNotFoundException("User does not exist."));
        //check if user belongs to the tenant
        if (!user.getTenantId().equals(tenantId)){
            throw new RuntimeException(" user does not belong to the tenant.");
        }

        user.setEnabled(false);

        this.userRepository.save(user);

        log.info("User disabled successfully");
    }

    @Override
    public void createUser(UserRequest userRequest) {
        final String tenantId = TenantContext.getCurrentTenant();
        //validate if username already exist
        if (this.userRepository.existsByUsername(userRequest.getUsername())){
            throw new RuntimeException("Username already exists");
        }

        //validate if email already exist
        if (this.userRepository.existsByEmail(userRequest.getEmail())){
            throw new RuntimeException("Email already exists.");
        }

        //validate role (cannot be PLATFORM_ADMIN)
        // Tenant uses this functionality to create their users
        if (userRequest.getRole() == UserRole.ROLE_PLATFORM_ADMIN){
            throw new RuntimeException("Platform admin cannot be selected as a role.");
        }

        final User user = this.userMapper.toUser(userRequest);
        user.setTenant(Tenant.builder().id(tenantId).build());
        user.setPassword(this.passwordEncoder.encode(userRequest.getPassword()));
        this.userRepository.save(user);
        log.info("User created successfully");

    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.userRepository.findByUsername(username)
                .orElseThrow(()-> new UsernameNotFoundException("No use was found with username: "+username));
    }
}
