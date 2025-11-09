package com.se173451.msblindbox.controller;

import com.se173451.msblindbox.dto.BlindBoxRequest;
import com.se173451.msblindbox.dto.BlindBoxResponse;
import com.se173451.msblindbox.service.BlindBoxService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/blindboxes")
@RequiredArgsConstructor
public class BlindBoxController {

    private final BlindBoxService blindBoxService;

    @GetMapping
    public ResponseEntity<List<BlindBoxResponse>> getAllBlindBoxes() {
        List<BlindBoxResponse> blindBoxes = blindBoxService.getAllBlindBoxes();
        return ResponseEntity.ok().body(blindBoxes);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteBlindBox(
            @PathVariable Integer id,
            @RequestHeader("X-User-Role") String roleHeader) {
        int role = Integer.parseInt(roleHeader);
        if (role != 1) {
            return ResponseEntity.status(403)
                    .body("Only Administrator can delete");
        }
        blindBoxService.deleteBlindBox(id);
        return ResponseEntity.ok("Deleted successfully");

    }

    @PostMapping
    public ResponseEntity<?> createBlindBox(
            @Valid @RequestBody BlindBoxRequest request,
            @RequestHeader("X-User-Role") String roleHeader) {
        int role = Integer.parseInt(roleHeader);
        if (role != 1) {
            return ResponseEntity.status(403)
                    .body("Only Administrator can create");
        }

        blindBoxService.createBlindBox(request);
        return ResponseEntity.status(201).body("Created successfully");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateBlindBox(
            @PathVariable Integer id,
            @RequestBody @Valid BlindBoxRequest request,
            @RequestHeader("X-User-Role") String roleHeader) {
        int role = Integer.parseInt(roleHeader);
        if (role != 1) {
            return ResponseEntity.status(403)
                    .body("Only Administrator can update");
        }

        blindBoxService.updateBlindBox(id, request);
        return ResponseEntity.ok("Updated successfully");

    }


}
