package com.se173451.msbrand.controller;

import com.se173451.msbrand.dto.BlindBoxDTO;
import com.se173451.msbrand.service.BlindBoxService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/blindboxes")
@RequiredArgsConstructor
@Slf4j
public class BlindBoxController {

    private final BlindBoxService blindBoxService;

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBlindBox(@PathVariable Integer id) {
        log.info("Deleting blind box ID: {}", id);
        blindBoxService.deleteBlindBox(id);
        return ResponseEntity.ok("Deleted successfully");

    }

    @PostMapping
    public ResponseEntity<String> addBlindBoxToBrand(@RequestBody BlindBoxDTO blindBoxDTO) {
        log.info("Adding blind box to brand: {}", blindBoxDTO);
        blindBoxService.addBlindBox(blindBoxDTO);
        return ResponseEntity.ok("Added successfully");

    }

    @PutMapping("/{blindBoxId}")
    public ResponseEntity<String> updateBlindBoxInBrand(
            @PathVariable Integer blindBoxId,
            @RequestBody BlindBoxDTO blindBoxDTO) {
        blindBoxService.updateBlindBox(blindBoxId, blindBoxDTO);
        return ResponseEntity.ok("Updated successfully");

    }

}
