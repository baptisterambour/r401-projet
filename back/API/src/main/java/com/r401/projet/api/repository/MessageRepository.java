package com.r401.projet.api.repository;

import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface MessageRepository extends JpaRepository<ChatMessage, Long> {
    Optional<List<ChatMessage>> findChatMessageByReceiverId(Long receiver_id);
    Optional<List<ChatMessage>> findChatMessageBySenderId(Long sender_id);
}
