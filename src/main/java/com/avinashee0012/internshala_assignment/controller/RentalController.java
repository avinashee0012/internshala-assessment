package com.avinashee0012.internshala_assignment.controller;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.avinashee0012.internshala_assignment.dto.request.CarRentalRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.RentalResponseDto;
import com.avinashee0012.internshala_assignment.service.RentalService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/rentals")
@RequiredArgsConstructor
public class RentalController {

    private final RentalService rentalService;

    @PostMapping
    @PreAuthorize("hasRole('CUSTOMER')")
    public ResponseEntity<RentalResponseDto> rentCar(@RequestBody @Valid CarRentalRequestDto request){
        return ResponseEntity.status(HttpStatus.CREATED).body(rentalService.rentCar(request));
    }

    @GetMapping
    public ResponseEntity<Page<RentalResponseDto>> getAllBookedCars(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        return ResponseEntity.status(HttpStatus.OK).body(rentalService.getAllBookedCars(page, size));
    }

    @GetMapping("/agency")
    @PreAuthorize("hasRole('AGENCY')")
    public ResponseEntity<Page<com.avinashee0012.internshala_assignment.dto.response.AgencyBookingResponseDto>> getAgencyBookings(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(rentalService.getBookingsForAgency(page, size));
    }

}
