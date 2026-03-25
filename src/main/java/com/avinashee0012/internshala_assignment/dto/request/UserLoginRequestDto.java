package com.avinashee0012.internshala_assignment.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginRequestDto {

    @Size(max = 100) // to stop abuse
    @NotBlank(message = "Email cannot be empty")
    private String email;

    @Size(max = 50) // to stop abuse
    @NotBlank(message = "Password cannot be empty")
    private String password;
}
