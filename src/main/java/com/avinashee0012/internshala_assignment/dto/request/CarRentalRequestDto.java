package com.avinashee0012.internshala_assignment.dto.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CarRentalRequestDto {

    private Long carId; 
    private LocalDate startDate;
    private Integer numberOfDays;
}
