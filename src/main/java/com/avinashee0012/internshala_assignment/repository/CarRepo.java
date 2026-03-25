package com.avinashee0012.internshala_assignment.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.avinashee0012.internshala_assignment.entity.Car;

@Repository
public interface CarRepo extends JpaRepository<Car, Long> {

    Page<Car> findByAgencyId(Long agencyId, Pageable pageable);

    Page<Car> findAll(Pageable pageable);
    
    boolean existsByRegNumber(String regNumber);
    
}
