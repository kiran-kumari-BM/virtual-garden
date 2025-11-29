package com.example.garden;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class VirtualHerbGardenApplication {

    public static void main(String[] args) {
        SpringApplication.run(VirtualHerbGardenApplication.class, args);
    }
}
