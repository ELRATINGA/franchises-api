package com.example.franchises.dto;

import jakarta.validation.constraints.NotBlank;

public record FranchiseRequest(
    @NotBlank 
    String name
) {}