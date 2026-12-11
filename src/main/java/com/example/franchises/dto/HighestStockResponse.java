package com.example.franchises.dto;

public record HighestStockResponse (
    Long idProduct,
    String productName,
    Integer stock,
    Long idLocation,
    String locationName
) {}