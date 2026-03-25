package com.avinashee0012.internshala_assignment.service;

import org.springframework.data.domain.Page;

import com.avinashee0012.internshala_assignment.dto.request.CarRentalRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.RentalResponseDto;

import com.avinashee0012.internshala_assignment.dto.response.AgencyBookingResponseDto;

public interface RentalService {

    RentalResponseDto rentCar(CarRentalRequestDto request);

    Page<RentalResponseDto> getAllBookedCars(int page, int size);

    Page<AgencyBookingResponseDto> getBookingsForAgency(int page, int size);
}
