package com.avinashee0012.internshala_assignment.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Value;

@Value
public class RentalResponseDto {

    private Long id;
    private Long userId;
    private Long carId;
    private LocalDate startDate;
    private Integer numberOfDays;
    private Double total;
    private LocalDateTime createdAt;
}
