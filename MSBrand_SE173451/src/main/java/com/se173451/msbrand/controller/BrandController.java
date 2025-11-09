package com.se173451.msbrand.controller;

import com.se173451.msbrand.service.BrandService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/brands")
@RequiredArgsConstructor
@Slf4j
public class BrandController {

    private final BrandService brandService;

    @GetMapping("/{brandId}/exists")
    public ResponseEntity<Boolean> brandExists(@PathVariable Integer brandId) {
        log.info("Checking if brand exists with ID: {}", brandId);
        log.info("Brand exists: {}", brandService.brandExists(brandId));
        return ResponseEntity.ok(brandService.brandExists(brandId));
    }
}
