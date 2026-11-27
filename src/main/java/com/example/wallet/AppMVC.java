package com.example.wallet;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AppMVC {
    public static void main(String[] args) {

        ConfigurableApplicationContext context = SpringApplication.run(AppMVC.class, args);

    }
}
