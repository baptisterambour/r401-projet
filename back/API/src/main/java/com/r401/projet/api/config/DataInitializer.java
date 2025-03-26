package com.r401.projet.api.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    private final UserInitializer userInitializer;
    private final MessageInitializer messageInitializer;

    public DataInitializer(UserInitializer userInitializer, MessageInitializer messageInitializer) {
        this.userInitializer = userInitializer;
        this.messageInitializer = messageInitializer;
    }

    @Override
    public void run(String... args) throws Exception {
        userInitializer.init();
        messageInitializer.init();
    }
}
