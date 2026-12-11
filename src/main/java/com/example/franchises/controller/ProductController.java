package com.example.franchises.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.franchises.dto.ProductRequest;
import com.example.franchises.service.ProductService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService service;

    @PostMapping("/location/{idLocation}/products")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@PathVariable Long idLocation, @Valid @RequestBody ProductRequest req) {
        service.createLocation(idLocation, req);
    }

    @DeleteMapping("/location/{idLocation}/products/{IdProduct}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long idLocation, @PathVariable Long IdProduct) {
        service.deleteProduct(idLocation, IdProduct);
    }

    @PatchMapping("/products/{id}/stock")
    public void updateStock(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        service.updateProductStock(id, req);
    }

    @PatchMapping("/products/{id}/name")
    public void updateName(@PathVariable Long id, @Valid @RequestBody ProductRequest req) {
        service.updateProductName(id, req);
    }
}
