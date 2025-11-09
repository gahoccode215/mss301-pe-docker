package com.se173451.msaccount.service.impl;

import com.se173451.msaccount.dto.LoginRequest;
import com.se173451.msaccount.dto.LoginResponse;
import com.se173451.msaccount.entity.SystemAccount;
import com.se173451.msaccount.repository.SystemAccountRepository;
import com.se173451.msaccount.service.AuthService;
import com.se173451.msaccount.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final SystemAccountRepository systemAccountRepository;
    private final JwtUtil jwtUtil;


    @Override
    public LoginResponse login(LoginRequest request) {
        SystemAccount account = systemAccountRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        if (!account.getIsActive()) {
            throw new RuntimeException("Account is not active");
        }

        if (!account.getPassword().equals(request.getPassword())) {
            throw new RuntimeException("Invalid password");
        }

        return LoginResponse.builder()
                .accessToken(jwtUtil.generateToken(request.getEmail(), account.getAccountId(), account.getRole()))
                .message("Login successfully")
                .build();
    }
}
