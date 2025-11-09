package com.se173451.msbrand.service.impl;

import com.se173451.msbrand.repository.BrandRepository;
import com.se173451.msbrand.service.BrandService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BrandServiceImpl implements BrandService {
    private final BrandRepository brandRepository;

    @Override
    public boolean brandExists(Integer brandId) {
        log.info("Checking if brand exists with ID: {}", brandId);
        return brandRepository.existsById(brandId);
    }
}
