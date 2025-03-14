package com.r401.projet.api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserInitializer userInitializer;

    public DataInitializer(UserInitializer userInitializer) {
        this.userInitializer = userInitializer;
    }

    @Override
    public void run(String... args) throws Exception {
        userInitializer.init();
    }
}
