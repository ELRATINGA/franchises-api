package com.example.franchises.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.franchises.entity.Franchise;

public interface FranchiseRepository extends JpaRepository<Franchise, Long> {

    
}
