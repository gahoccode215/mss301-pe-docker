package com.se173451.msblindbox.service;

import com.se173451.msblindbox.dto.BlindBoxRequest;
import com.se173451.msblindbox.dto.BlindBoxResponse;

import java.util.List;

public interface BlindBoxService {
    List<BlindBoxResponse> getAllBlindBoxes();
    void deleteBlindBox(int id);
    void createBlindBox(BlindBoxRequest request);
    void updateBlindBox(Integer id, BlindBoxRequest request);
}
