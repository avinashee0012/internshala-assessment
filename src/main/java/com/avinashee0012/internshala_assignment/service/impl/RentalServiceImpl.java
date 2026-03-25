package com.avinashee0012.internshala_assignment.service.impl;

import java.time.LocalDate;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.avinashee0012.internshala_assignment.config.security.CurrentUserProvider;
import com.avinashee0012.internshala_assignment.dto.request.CarRentalRequestDto;
import com.avinashee0012.internshala_assignment.dto.response.RentalResponseDto;
import com.avinashee0012.internshala_assignment.dto.response.AgencyBookingResponseDto;
import com.avinashee0012.internshala_assignment.repository.UserRepo;
import com.avinashee0012.internshala_assignment.entity.Car;
import com.avinashee0012.internshala_assignment.entity.Rental;
import com.avinashee0012.internshala_assignment.entity.User;
import com.avinashee0012.internshala_assignment.repository.CarRepo;
import com.avinashee0012.internshala_assignment.repository.RentalRepo;
import com.avinashee0012.internshala_assignment.service.RentalService;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RentalServiceImpl implements RentalService {

    private final RentalRepo rentalRepo;
    private final CarRepo carRepo;
    private final UserRepo userRepo;
    private final CurrentUserProvider currentUserProvider;
    @Override
    public Page<AgencyBookingResponseDto> getBookingsForAgency(int page, int size) {
        Long agencyId = currentUserProvider.getAuthenticatedUser().getId();
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        // Find all rentals for cars owned by this agency
        Page<Rental> rentals = rentalRepo.findByCarAgencyId(agencyId, pageable);
        return rentals.map(rental -> {
            Car car = carRepo.findById(rental.getCarId()).orElse(null);
            User customer = userRepo.findById(rental.getUserId()).orElse(null);
            return new AgencyBookingResponseDto(
                rental.getId(),
                car != null ? car.getModel() : null,
                car != null ? car.getRegNumber() : null,
                customer != null ? customer.getName() : null,
                customer != null ? customer.getEmail() : null,
                rental.getStartDate(),
                rental.getNumberOfDays(),
                rental.getCreatedAt()
            );
        });
    }

    @Override
    public RentalResponseDto rentCar(CarRentalRequestDto request) {
        User user = currentUserProvider.getAuthenticatedUser();
        Car car = carRepo.findById(request.getCarId()).orElseThrow(() -> new EntityNotFoundException("Car not found"));
        if (request.getNumberOfDays() <= 0)
            throw new IllegalArgumentException("Number of days must be greater than 0");
        if (request.getStartDate().isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Start date cannot be in the past");
        Rental rental = new Rental(user.getId(), car.getId(), request.getStartDate(), request.getNumberOfDays());
        Rental savedRental = rentalRepo.save(rental);
        double total = car.getRentPerDay() * request.getNumberOfDays();
        return toResponseDto(savedRental, total);
    }

    @Override
    public Page<RentalResponseDto> getAllBookedCars(int page, int size) {
        User user = currentUserProvider.getAuthenticatedUser();
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return rentalRepo.findByUserId(user.getId(), pageable)
                .map(rental -> {
                    Car car = carRepo.findById(rental.getCarId())
                            .orElseThrow(() -> new EntityNotFoundException("Car not found"));
                    double total = car.getRentPerDay() * rental.getNumberOfDays();
                    return toResponseDto(rental, total);
                });
    }

    // HELPER METHOD
    private RentalResponseDto toResponseDto(Rental rental, double total) {
        return new RentalResponseDto(rental.getId(), rental.getUserId(), rental.getCarId(), rental.getStartDate(),
                rental.getNumberOfDays(), total, rental.getCreatedAt());
    }
}
