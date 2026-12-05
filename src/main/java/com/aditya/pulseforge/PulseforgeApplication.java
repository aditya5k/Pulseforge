package com.aditya.pulseforge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class PulseforgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(PulseforgeApplication.class, args);
    }
}