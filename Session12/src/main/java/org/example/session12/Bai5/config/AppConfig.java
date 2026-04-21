package org.example.session12.Bai5.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;

@Component
public class AppConfig {

    @Value("${hospital.name}")
    private String hospitalName;

    @PostConstruct
    public void init() {
        System.out.println("Hospital: " + hospitalName);
    }
}