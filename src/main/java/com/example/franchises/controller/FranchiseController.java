package com.example.franchises.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.franchises.dto.FranchiseRequest;
import com.example.franchises.dto.HighestStockResponse;
import com.example.franchises.entity.Product;
import com.example.franchises.service.FranchiseService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/franchises")
@RequiredArgsConstructor
public class FranchiseController {
    private final FranchiseService service;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@Valid @RequestBody FranchiseRequest req) {
        service.createFranchise(req);
    }

    @PatchMapping("/{id}")
    public void  updateName(@PathVariable Long id, @Valid @RequestBody FranchiseRequest req) {
        service.updateFranchiseName(id, req);
    }

    @GetMapping("/{id}/highestStock")
    public List<HighestStockResponse> topStock(@PathVariable Long id) {
        return service.findProductHighestStockByFranchise(id);
    }
}
