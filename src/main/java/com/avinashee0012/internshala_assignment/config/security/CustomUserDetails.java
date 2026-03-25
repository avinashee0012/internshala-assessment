package com.avinashee0012.internshala_assignment.config.security;

import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.avinashee0012.internshala_assignment.entity.User;

import lombok.Getter;

@Getter
public class CustomUserDetails implements UserDetails {
    private String username;
    private String password;
    private List<GrantedAuthority> authorities;

    public CustomUserDetails(User user) {
        this.username = user.getEmail(); // email is used as username
        this.password = user.getPassword();
        this.authorities = List.of((GrantedAuthority) new SimpleGrantedAuthority("ROLE_" + user.getRole().name()));
    }
}
