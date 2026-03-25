package com.avinashee0012.internshala_assignment.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Value;

@Value
public class AgencyBookingResponseDto {
    Long bookingId;
    String carModel;
    String carRegNumber;
    String customerName;
    String customerEmail;
    LocalDate startDate;
    Integer numberOfDays;
    LocalDateTime createdAt;
}