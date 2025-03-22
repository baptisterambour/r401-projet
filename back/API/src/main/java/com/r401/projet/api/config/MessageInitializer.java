package com.r401.projet.api.config;

import com.r401.projet.api.repository.MessageRepository;
import com.r401.projet.api.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class MessageInitializer {
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    public void init() {

    }
}
