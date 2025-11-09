package com.se173451.msblindbox;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsBlindBoxSe173451Application {

    public static void main(String[] args) {
        SpringApplication.run(MsBlindBoxSe173451Application.class, args);
    }

}
