package com.avinashee0012.internshala_assignment.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.authorization.AuthorizationDeniedException;
import org.springframework.stereotype.Service;

import com.avinashee0012.internshala_assignment.config.security.CurrentUserProvider;
import com.avinashee0012.internshala_assignment.dto.request.CarAddRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.CarResponseDto;
import com.avinashee0012.internshala_assignment.entity.Car;
import com.avinashee0012.internshala_assignment.exception.CustomDuplicateEntityException;
import com.avinashee0012.internshala_assignment.repository.CarRepo;
import com.avinashee0012.internshala_assignment.service.CarService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CarServiceImpl implements CarService {

    private final CarRepo carRepo;
    private final CurrentUserProvider currentUserProvider;

    @Override
    public CarResponseDto addCar(CarAddRequestDto request) {
        Long agencyId = currentUserProvider.getAuthenticatedUser().getId();
        if (carRepo.existsByRegNumber(request.getRegNumber()))
            throw new CustomDuplicateEntityException("Car - " + request.getRegNumber());
        Car car = new Car(agencyId, request.getModel(), request.getRegNumber(), request.getSeats(),
                request.getRentPerDay());
        Car savedCar = carRepo.save(car);
        return toResponseDto(savedCar);
    }

    @Override
    public CarResponseDto getCarById(Long carId) {
        Car car = carRepo.findById(carId).orElseThrow(() -> new EntityNotFoundException("Car not found"));
        return toResponseDto(car);
    }

    @Override
    public Page<CarResponseDto> getCars(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return carRepo.findAll(pageable).map(this::toResponseDto);
    }

    @Override
    public Page<CarResponseDto> getListedCars(int page, int size) {
        Long agencyId = currentUserProvider.getAuthenticatedUser().getId();
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return carRepo.findByAgencyId(agencyId, pageable).map(this::toResponseDto);
    }

    @Override
    public CarResponseDto updateCar(Long carId, CarAddRequestDto request) {
        Car car = carRepo.findById(carId).orElseThrow(() -> new EntityNotFoundException("Car not found"));
        Long agencyId = currentUserProvider.getAuthenticatedUser().getId();
        if (!car.getAgencyId().equals(agencyId)) {
            throw new AuthorizationDeniedException("Unauthorized Access");
        }
        car.setModel(request.getModel());
        car.setRegNumber(request.getRegNumber());
        car.setSeats(request.getSeats());
        car.setRentPerDay(request.getRentPerDay());
        Car updatedCar = carRepo.save(car);
        return toResponseDto(updatedCar);
    }

    // HELPER METHOD
    private CarResponseDto toResponseDto(Car car) {
        return new CarResponseDto(car.getId(), car.getAgencyId(), car.getModel(), car.getRegNumber(), car.getSeats(),
                car.getRentPerDay(), car.getCreatedAt());
    }
}
