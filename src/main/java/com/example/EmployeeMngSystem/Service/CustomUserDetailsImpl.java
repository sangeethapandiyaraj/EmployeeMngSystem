package com.example.EmployeeMngSystem.Service;

import com.example.EmployeeMngSystem.Entity.NewUser;
import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsImpl implements UserDetails {
    private Logger logger = LoggerFactory.getLogger(CustomUserDetailsImpl.class);

    private String userName;
    private String password;
    private Collection<? extends GrantedAuthority> roles;

    public CustomUserDetailsImpl() {

    }
    public CustomUserDetailsImpl(NewUser newUser) {
        this.userName = newUser.getUserName();
        this.password = newUser.getPassword();
        //string to array. Then array to collections
        //String rolesArray[] = newUser.getRoles().split(",")
        List<String> roles =
                Arrays.stream(newUser.getRoles().split(","))
                        .map(String::trim)
                        .collect(Collectors.toList());
       this.roles = roles.stream().map(role -> "ROLE_"+ role).map(SimpleGrantedAuthority::new).toList();
    }
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return roles;
    }

    @Override
    public @Nullable String getPassword() {
        logger.info("password:{}",password);
        return password;
    }

    @Override
    public String getUsername() {
        logger.info("username:{}",userName);
        return userName;
    }

    @Override
    public boolean isAccountNonExpired() {
        return UserDetails.super.isAccountNonExpired();
    }

    @Override
    public boolean isAccountNonLocked() {
        return UserDetails.super.isAccountNonLocked();
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return UserDetails.super.isCredentialsNonExpired();
    }

    @Override
    public boolean isEnabled() {
        return UserDetails.super.isEnabled();
    }
}
