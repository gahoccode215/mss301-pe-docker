package com.se173451.msblindbox.client;

import com.se173451.msblindbox.dto.BlindBoxDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "brand-service", url = "${brand.service.url:http://ms-brand:8083}")
public interface BrandServiceClient {
    @DeleteMapping("/api/blindboxes/{blindBoxId}")
    void removeBlindBoxFromBrand(
            @PathVariable Integer blindBoxId);

    @PostMapping("/api/blindboxes")
    void addBlindBoxToBrand(
            @RequestBody BlindBoxDTO blindBoxDTO);

    @PutMapping("/api/blindboxes/{blindBoxId}")
    void updateBlindBoxInBrand(@PathVariable Integer blindBoxId, @RequestBody BlindBoxDTO blindBoxDTO);

    @GetMapping("/api/brands/{brandId}/exists")
    boolean brandExists(@PathVariable Integer brandId);
}
