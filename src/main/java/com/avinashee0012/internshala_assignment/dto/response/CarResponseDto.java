package com.avinashee0012.internshala_assignment.dto.response;

import java.time.LocalDateTime;

import lombok.Value;

@Value
public class CarResponseDto {

    private Long id;
    private Long agencyId;
    private String model;
    private String regNumber;
    private Integer seats;
    private Double rentPerDay;
    private LocalDateTime createdAt;
}
