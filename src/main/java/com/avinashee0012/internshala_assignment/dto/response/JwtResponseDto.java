package com.avinashee0012.internshala_assignment.dto.response;

import lombok.Value;

@Value
public class JwtResponseDto {
    String token;
    Long userId;
    String email;
    String roleName;
}