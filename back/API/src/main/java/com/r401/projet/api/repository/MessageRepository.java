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
    @Query("""
        SELECT DISTINCT u 
        FROM UserData u 
        JOIN ChatMessage m 
          ON (m.sender = u OR m.receiver = u) 
        WHERE u.id <> :userId 
          AND (m.sender.id = :userId OR m.receiver.id = :userId) 
        ORDER BY 
          (SELECT MAX(m2.timestamp) FROM ChatMessage m2 WHERE m2.sender = u AND m2.receiver.id = :userId) DESC NULLS LAST
    """)
    Optional<List<UserData>> findDistinctUsersByMessagesWithUserOrdered(@Param("userId") Long userId);
    @Query("""
        SELECT m, m.sender, m.receiver 
        FROM ChatMessage m 
        JOIN FETCH m.sender 
        JOIN FETCH m.receiver 
        WHERE (m.sender.id = :userId1 AND m.receiver.id = :userId2) 
           OR (m.sender.id = :userId2 AND m.receiver.id = :userId1) 
        ORDER BY m.timestamp ASC
    """)
    Optional<List<ChatMessage>> findMessagesBetweenUsers(@Param("userId1") Long userId1, @Param("userId2") Long userId2);

    @Query("""
    SELECT m, m.sender, m.receiver 
    FROM ChatMessage m 
    JOIN FETCH m.sender 
    JOIN FETCH m.receiver 
    WHERE LOWER(m.content) LIKE LOWER(CONCAT('%', :keyword, '%')) 
    AND (LOWER(m.sender.username) LIKE LOWER(:user) OR LOWER(m.receiver.username) LIKE LOWER(:user))
    ORDER BY m.timestamp DESC
    """)
    Optional<List<ChatMessage>> findMessagesByContent(@Param("user") String username, @Param("keyword") String keyword);

    @Query("""
        SELECT m
        FROM ChatMessage m
        WHERE m.sender.username LIKE :username
        ORDER BY m.timestamp DESC
    """)
    Optional<List<ChatMessage>> findAllMessageByUsername(@Param("username") String username);
}
