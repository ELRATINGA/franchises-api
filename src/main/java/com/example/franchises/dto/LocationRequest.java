package com.example.franchises.dto;

import com.example.franchises.entity.Franchise;

import jakarta.validation.constraints.NotBlank;

public record LocationRequest(
    
    Franchise franchise,

    @NotBlank
    String name
) {}
