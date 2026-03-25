package com.avinashee0012.internshala_assignment.service.impl;

import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.avinashee0012.internshala_assignment.config.jwt.JwtService;
import com.avinashee0012.internshala_assignment.dto.request.UserLoginRequestDto;
import com.avinashee0012.internshala_assignment.dto.request.UserRegisterRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.JwtResponseDto;
import com.avinashee0012.internshala_assignment.dto.response.UserResponseDto;
import com.avinashee0012.internshala_assignment.entity.User;
import com.avinashee0012.internshala_assignment.exception.CustomDuplicateEntityException;
import com.avinashee0012.internshala_assignment.repository.UserRepo;
import com.avinashee0012.internshala_assignment.service.UserService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    @Override
    public UserResponseDto registerUser(UserRegisterRequestDto request) {
        String email = request.getEmail().toLowerCase().trim();
        if (userRepo.findByEmail(email).isPresent()) {
            throw new CustomDuplicateEntityException("User - " + email);
        }
        String encryptedPassword = passwordEncoder.encode(request.getPassword());
        User user = new User(request.getName(), email, encryptedPassword, request.getRole());
        User savedUser = userRepo.save(user);
        return new UserResponseDto(savedUser.getId(), savedUser.getName(), email,
                savedUser.getRole().name(), savedUser.getCreatedAt());
    }

    @Override
    public JwtResponseDto loginUser(UserLoginRequestDto request) {
        String email = request.getEmail().toLowerCase().trim();
        User user = userRepo.findByEmail(email).orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        String jwtToken = jwtService.generateToken(user);
        return new JwtResponseDto(jwtToken, user.getId(), user.getEmail(), user.getRole().name());
    }
}
