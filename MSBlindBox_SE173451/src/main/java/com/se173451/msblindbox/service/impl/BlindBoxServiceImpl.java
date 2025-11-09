package com.se173451.msblindbox.service.impl;

import com.se173451.msblindbox.client.BrandServiceClient;
import com.se173451.msblindbox.dto.BlindBoxDTO;
import com.se173451.msblindbox.dto.BlindBoxRequest;
import com.se173451.msblindbox.dto.BlindBoxResponse;
import com.se173451.msblindbox.entity.BlindBox;
import com.se173451.msblindbox.entity.BlindBoxCategory;
import com.se173451.msblindbox.repository.BlindBoxCategoryRepository;
import com.se173451.msblindbox.repository.BlindBoxRepository;
import com.se173451.msblindbox.service.BlindBoxService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class BlindBoxServiceImpl implements BlindBoxService {

    private final BlindBoxRepository blindBoxRepository;
    private final BrandServiceClient brandServiceClient;
    private final BlindBoxCategoryRepository blindBoxCategoryRepository;

    @Override
    public List<BlindBoxResponse> getAllBlindBoxes() {
        List<BlindBox> blindBoxes = blindBoxRepository.findAll();

        return blindBoxes.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteBlindBox(int id) {
        BlindBox blindBox = blindBoxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BlindBox not found"));

        Integer brandId = blindBox.getBrandId();
        blindBoxRepository.deleteById(id);

        if (brandId != null) {
            try {
                brandServiceClient.removeBlindBoxFromBrand(id);
            } catch (Exception e) {
                log.error("Failed to notify Brand Service: {}", e.getMessage());
            }
        }
    }

    @Override
    @Transactional
    public void createBlindBox(BlindBoxRequest request) {
        BlindBoxCategory category = blindBoxCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category ID " + request.getCategoryId() + " not found"));

        boolean brandExists = brandServiceClient.brandExists(request.getBrandId());
        if (!brandExists) {
            throw new RuntimeException("Brand ID " + request.getBrandId() + " not found");
        }

        BlindBox blindBox = BlindBox.builder()
                .name(request.getName())
                .blindBoxCategory(category)
                .brandId(request.getBrandId())
                .rarity(request.getRarity())
                .price(request.getPrice())
                .releaseDate(new Date())
                .stock(request.getStock())
                .build();

        BlindBox saved = blindBoxRepository.save(blindBox);

        try {
            BlindBoxDTO dto = BlindBoxDTO.builder()
                    .blindBoxId(saved.getBlindBoxId())
                    .name(saved.getName())
                    .categoryId(saved.getBlindBoxCategory().getCategoryId())
                    .brandId(saved.getBrandId())
                    .rarity(saved.getRarity())
                    .price(saved.getPrice())
                    .releaseDate(saved.getReleaseDate())
                    .stock(saved.getStock())
                    .build();
            brandServiceClient.addBlindBoxToBrand(dto);
        } catch (Exception ex) {
            log.error("Could not update brand service: {}", ex.getMessage());
        }
    }

    @Override
    @Transactional
    public void updateBlindBox(Integer id, BlindBoxRequest request) {
        BlindBox blindBox = blindBoxRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("BlindBox not found"));

        BlindBoxCategory category = blindBoxCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        boolean brandExists = brandServiceClient.brandExists(request.getBrandId());
        if (!brandExists) {
            throw new RuntimeException("Brand ID " + request.getBrandId() + " not found");
        }

        blindBox.setName(request.getName());
        blindBox.setBlindBoxCategory(category);
        blindBox.setBrandId(request.getBrandId());
        blindBox.setRarity(request.getRarity());
        blindBox.setPrice(request.getPrice());
        blindBox.setStock(request.getStock());

        BlindBox updated = blindBoxRepository.save(blindBox);

        try {
            BlindBoxDTO dto = BlindBoxDTO.builder()
                    .blindBoxId(id)
                    .name(updated.getName())
                    .categoryId(updated.getBlindBoxCategory().getCategoryId())
                    .brandId(updated.getBrandId())
                    .rarity(updated.getRarity())
                    .price(updated.getPrice())
                    .releaseDate(updated.getReleaseDate())
                    .stock(updated.getStock())
                    .build();
            brandServiceClient.updateBlindBoxInBrand(id, dto);
        } catch (Exception ex) {
            log.error("Could not update brand service: {}", ex.getMessage());
        }
    }




    private BlindBoxResponse mapToResponse(BlindBox blindBox) {
        return BlindBoxResponse.builder()
                .blindBoxId(blindBox.getBlindBoxId())
                .name(blindBox.getName())
                .categoryId(blindBox.getBlindBoxCategory() != null ?
                        blindBox.getBlindBoxCategory().getCategoryId() : null)
                .categoryName(blindBox.getBlindBoxCategory() != null ?
                        blindBox.getBlindBoxCategory().getCategoryName() : null)
                .brandId(blindBox.getBrandId())
                .rarity(blindBox.getRarity())
                .price(blindBox.getPrice())
                .releaseDate(blindBox.getReleaseDate())
                .stock(blindBox.getStock())
                .build();
    }
}
