package com.avinashee0012.internshala_assignment.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.avinashee0012.internshala_assignment.entity.Rental;

@Repository
public interface RentalRepo extends JpaRepository<Rental, Long> {

    Page<Rental> findByUserId(Long userId, Pageable pageable);
    
    Page<Rental> findByCarId(Long carId, Pageable pageable);

    // Custom query to find rentals for cars owned by a specific agency
    @Query("SELECT r FROM Rental r JOIN Car c ON r.carId = c.id WHERE c.agencyId = :agencyId")
    Page<Rental> findByCarAgencyId(@Param("agencyId") Long agencyId, Pageable pageable);
}
