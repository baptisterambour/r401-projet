package com.r401.projet.api.repository;

import com.r401.projet.api.model.ChatMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByReceiverUsername(String username);
}
