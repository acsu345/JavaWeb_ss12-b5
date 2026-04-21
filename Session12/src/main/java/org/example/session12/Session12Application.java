package org.example.session12;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session12Application {

    public static void main(String[] args) {
        SpringApplication.run(Session12Application.class, args);
    }

    @Bean
    CommandLineRunner init() {
        return args -> {
            System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
        };
    }

}
