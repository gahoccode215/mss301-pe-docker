package com.se173451.msaccount.service;

import com.se173451.msaccount.dto.LoginRequest;
import com.se173451.msaccount.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest request);
}
