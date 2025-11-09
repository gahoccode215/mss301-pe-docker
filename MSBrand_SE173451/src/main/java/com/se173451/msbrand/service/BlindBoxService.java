package com.se173451.msbrand.service;

import com.se173451.msbrand.dto.BlindBoxDTO;

public interface BlindBoxService {
    void deleteBlindBox(int blindBoxId);
    void addBlindBox(BlindBoxDTO blindBoxDTO);
    void updateBlindBox(int blindBoxId, BlindBoxDTO blindBoxDTO);
}
