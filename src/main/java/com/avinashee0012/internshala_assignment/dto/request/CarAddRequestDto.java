package com.avinashee0012.internshala_assignment.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarAddRequestDto {

    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotBlank(message = "Registration Number cannot be empty")
    private String regNumber;

    @NotNull(message = "Number of seats are required")
    private Integer seats;

    @NotNull(message = "Rent per day is required")
    private Double rentPerDay;
}
