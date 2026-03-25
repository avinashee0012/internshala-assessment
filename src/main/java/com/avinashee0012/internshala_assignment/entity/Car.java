package com.avinashee0012.internshala_assignment.entity;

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
@Table(name = "cars")
@Getter
@NoArgsConstructor
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long agencyId;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false, unique = true)
    private String regNumber;

    @Column(nullable = false)
    private Integer seats;

    @Column(nullable = false)
    private Double rentPerDay;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public Car(Long agencyId, String model, String regNumber, Integer seats, Double rentPerDay) {
        this.agencyId = agencyId;
        this.model = model;
        this.regNumber = regNumber;
        this.seats = seats;
        this.rentPerDay = rentPerDay;
    }

    // SETTER METHOD
    public void setModel(String model) {
        this.model = model;
    }

    public void setRegNumber(String regNumber) {
        this.regNumber = regNumber;
    }

    public void setSeats(Integer seats) {
        this.seats = seats;
    }

    public void setRentPerDay(Double rentPerDay) {
        this.rentPerDay = rentPerDay;
    }

}
