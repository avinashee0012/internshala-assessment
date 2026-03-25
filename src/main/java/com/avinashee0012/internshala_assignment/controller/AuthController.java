package com.avinashee0012.internshala_assignment.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.avinashee0012.internshala_assignment.dto.request.UserLoginRequestDto;
import com.avinashee0012.internshala_assignment.dto.request.UserRegisterRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.JwtResponseDto;
import com.avinashee0012.internshala_assignment.dto.response.UserResponseDto;
import com.avinashee0012.internshala_assignment.service.UserService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> registerUser(@RequestBody @Valid UserRegisterRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.registerUser(request));
    }

    @PostMapping("/login")
    public ResponseEntity<JwtResponseDto> loginUser(@RequestBody @Valid UserLoginRequestDto request){
        return ResponseEntity.status(HttpStatus.OK).body(userService.loginUser(request));
    }
}
