package com.se173451.msaccount.config;

import com.se173451.msaccount.entity.SystemAccount;
import com.se173451.msaccount.repository.SystemAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {

    private final SystemAccountRepository systemAccountRepository;

    @Override
    public void run(String... args) {
        if (systemAccountRepository.count() > 0) {
            log.info("Database already initialized. Skipping data initialization.");
            return;
        }

        List<SystemAccount> accounts = List.of(
                SystemAccount.builder()
                        .username("adminsys")
                        .email("admin@blindboxes.vn")
                        .password("@2")
                        .role(1)
                        .isActive(true)
                        .build(),

                SystemAccount.builder()
                        .username("johndoe")
                        .email("john@blindboxes.vn")
                        .password("@2")
                        .role(4)
                        .isActive(true)
                        .build(),

                SystemAccount.builder()
                        .username("modmichel")
                        .email("michel@blindboxes.vn")
                        .password("@2")
                        .role(2)
                        .isActive(true)
                        .build(),

                SystemAccount.builder()
                        .username("vanvan")
                        .email("vanavan@blindboxes.vn")
                        .password("@2")
                        .role(4)
                        .isActive(false)
                        .build(),

                SystemAccount.builder()
                        .username("devops")
                        .email("dev@blindboxes.vn")
                        .password("@2")
                        .role(3)
                        .isActive(true)
                        .build()
        );

        systemAccountRepository.saveAll(accounts);
        log.info("Initialized {} system accounts.", accounts.size());
    }
}
