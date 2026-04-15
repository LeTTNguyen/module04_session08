package com.ra;

import com.ra.service.IFileStorageService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session08Application {

    public static void main(String[] args) {
        SpringApplication.run(Session08Application.class, args);
    }

    @Bean
    public CommandLineRunner init(IFileStorageService fileStorageService) {
        return args -> {
            fileStorageService.init();
        };
    }

}
