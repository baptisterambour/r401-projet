package com.r401.projet.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Entity
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false,referencedColumnName = "id")
    @JsonBackReference
    private UserData sender;

    @ManyToOne
    @JoinColumn(name = "receiver_id", nullable = false,referencedColumnName = "id")
    @JsonBackReference
    private UserData receiver;

    private String content;
    private LocalDateTime timestamp = LocalDateTime.now();
}
