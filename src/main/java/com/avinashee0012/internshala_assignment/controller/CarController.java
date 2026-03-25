package com.avinashee0012.internshala_assignment.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.avinashee0012.internshala_assignment.dto.request.CarAddRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.CarResponseDto;
import com.avinashee0012.internshala_assignment.service.CarService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    @PreAuthorize("hasRole('AGENCY')")
    public ResponseEntity<CarResponseDto> addCar(@RequestBody @Valid CarAddRequestDto request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(carService.addCar(request));
    }

    @GetMapping("/{carId}")
    public ResponseEntity<CarResponseDto> getCarById(@PathVariable Long carId) {
        return ResponseEntity.status(HttpStatus.OK).body(carService.getCarById(carId));
    }

    @GetMapping
    public ResponseEntity<Page<CarResponseDto>> getCars(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.status(HttpStatus.OK).body(carService.getCars(page, size));
    }

    @GetMapping("/agency")
    @PreAuthorize("hasRole('AGENCY')")
    public ResponseEntity<Page<CarResponseDto>> getListedCars(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.status(HttpStatus.OK).body(carService.getListedCars(page, size));
    }

    @PutMapping("/{carId}")
    @PreAuthorize("hasRole('AGENCY')")
    public ResponseEntity<CarResponseDto> updateCar(@PathVariable Long carId, @RequestBody @Valid CarAddRequestDto request) {
        return ResponseEntity.status(HttpStatus.OK).body(carService.updateCar(carId, request));
    }
}
