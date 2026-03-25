package com.avinashee0012.internshala_assignment.service;

import org.springframework.data.domain.Page;

import com.avinashee0012.internshala_assignment.dto.request.CarAddRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.CarResponseDto;

public interface CarService {

    CarResponseDto addCar(CarAddRequestDto request);

    CarResponseDto getCarById(Long carId);

    Page<CarResponseDto> getCars(int page, int size);

    Page<CarResponseDto> getListedCars(int page, int size);

    CarResponseDto updateCar(Long carId, CarAddRequestDto request);
    
}
