package com.avinashee0012.internshala_assignment.service;

import com.avinashee0012.internshala_assignment.dto.request.UserLoginRequestDto;
import com.avinashee0012.internshala_assignment.dto.request.UserRegisterRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.JwtResponseDto;
import com.avinashee0012.internshala_assignment.dto.response.UserResponseDto;

public interface UserService {

    UserResponseDto registerUser(UserRegisterRequestDto request);

    JwtResponseDto loginUser(UserLoginRequestDto request);
    
}
