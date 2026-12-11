package com.example.franchises.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.franchises.entity.Location;

public interface LocationRepository extends JpaRepository<Location, Long> {
    
}