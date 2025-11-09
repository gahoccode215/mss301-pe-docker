package com.se173451.msbrand.service.impl;

import com.se173451.msbrand.dto.BlindBoxDTO;
import com.se173451.msbrand.entity.BlindBox;
import com.se173451.msbrand.entity.Brand;
import com.se173451.msbrand.repository.BlindBoxRepository;
import com.se173451.msbrand.repository.BrandRepository;
import com.se173451.msbrand.service.BlindBoxService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class BlindBoxServiceImpl implements BlindBoxService {

    private final BlindBoxRepository blindBoxRepository;
    private final BrandRepository brandRepository;

    @Override
    @Transactional
    public void deleteBlindBox(int blindBoxId) {
        if (blindBoxRepository.existsById(blindBoxId)) {
            blindBoxRepository.deleteById(blindBoxId);
            log.info("Removed blind box ID: {} from Brand Service", blindBoxId);
        }
    }

    @Override
    @Transactional
    public void addBlindBox(BlindBoxDTO blindBoxDTO) {
        log.info("Adding blind box to brand: {}", blindBoxDTO);
        Brand brand = brandRepository.findById(blindBoxDTO.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        BlindBox blindBox = BlindBox.builder()
                .blindBoxId(blindBoxDTO.getBlindBoxId())
                .name(blindBoxDTO.getName())
                .categoryId(blindBoxDTO.getCategoryId())
                .rarity(blindBoxDTO.getRarity())
                .price(blindBoxDTO.getPrice())
                .releaseDate(blindBoxDTO.getReleaseDate())
                .stock(blindBoxDTO.getStock())
                .brand(brand)
                .build();

        blindBoxRepository.save(blindBox);
    }

    @Override
    @Transactional
    public void updateBlindBox(int blindBoxId, BlindBoxDTO blindBoxDTO) {
        BlindBox blindBox = blindBoxRepository.findById(blindBoxId)
                .orElseThrow(() -> new RuntimeException("BlindBox not found"));

        Brand brand = brandRepository.findById(blindBoxDTO.getBrandId())
                .orElseThrow(() -> new RuntimeException("Brand not found"));

        blindBox.setName(blindBoxDTO.getName());
        blindBox.setCategoryId(blindBoxDTO.getCategoryId());
        blindBox.setRarity(blindBoxDTO.getRarity());
        blindBox.setPrice(blindBoxDTO.getPrice());
        blindBox.setStock(blindBoxDTO.getStock());
        blindBox.setBrand(brand);

        blindBoxRepository.save(blindBox);
    }



}
