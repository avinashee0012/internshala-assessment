package com.avinashee0012.internshala_assignment.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "rentals")
@Getter
@NoArgsConstructor
public class Rental {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Long carId;

    @Column(nullable = false)
    private LocalDate startDate;

    @Column(nullable = false)
    private Integer numberOfDays;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Rental(Long userId, Long carId, LocalDate startDate, Integer numberOfDays) {
        this.userId = userId;
        this.carId = carId;
        this.startDate = startDate;
        this.numberOfDays = numberOfDays;
    }
    
}
