package com.avinashee0012.internshala_assignment.dto.response;

import java.time.LocalDateTime;

import lombok.Value;

@Value
public class UserResponseDto {

    Long id;
    String name;
    String email;
    String roleName;
    LocalDateTime createdAt;
}
