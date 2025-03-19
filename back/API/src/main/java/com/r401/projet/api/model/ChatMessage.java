package com.r401.projet.api.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false)
    private UserData sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id", nullable = false)
    private UserData receiver;

    private String content;
    private LocalDateTime timestamp = LocalDateTime.now();;
}
