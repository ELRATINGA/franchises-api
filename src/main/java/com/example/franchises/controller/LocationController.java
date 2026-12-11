package com.example.franchises.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.franchises.dto.LocationRequest;
import com.example.franchises.service.LocationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LocationController {
    private final LocationService service;

    @PostMapping("/franchises/{franchiseId}/location")
    @ResponseStatus(HttpStatus.CREATED)
    public void  create(@PathVariable Long franchiseId, @Valid @RequestBody LocationRequest req) {
        service.createLocation(franchiseId, req);
    }

    @PatchMapping("/location/{id}")
    public void  updateName(@PathVariable Long id, @Valid @RequestBody LocationRequest req) {
        service.updateLocationName(id, req);
    }
}
