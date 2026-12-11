package com.example.franchises.service;

import org.springframework.stereotype.Service;

import com.example.franchises.dto.LocationRequest;
import com.example.franchises.entity.Location;
import com.example.franchises.exception.NotFoundException;
import com.example.franchises.repository.LocationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;
    private final FranchiseService franchiseService;

    public Location getLocationById( Long idFLocation ) {

        return locationRepository.findById(idFLocation)
            .orElseThrow(() -> new NotFoundException("Location " + idFLocation + " not exist."));
    }

    public void createLocation( Long idFranchise, LocationRequest requets ) {

        Location location = new Location();

        location.setName(requets.name());
        location.setFranchise(franchiseService.getFranchiseById(idFranchise));

        locationRepository.save(location);
    }

    public void updateLocationName( Long idLocation, LocationRequest requets ) {

        Location location = getLocationById(idLocation);

        location.setName(requets.name());

        locationRepository.save(location);
    }

}
