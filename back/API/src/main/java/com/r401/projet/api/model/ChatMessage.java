package com.r401.projet.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * Représente un message dans le système de chat.
 * Cette classe stocke les informations d'un message entre deux utilisateurs,
 * incluant le contenu, l'expéditeur, le destinataire et l'horodatage.
 */
@NoArgsConstructor
@AllArgsConstructor
@Data
@ToString
@Entity
public class ChatMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Utilisateur qui envoie le message */
    @ManyToOne
    @JoinColumn(name = "sender_id", nullable = false,referencedColumnName = "id")
    @JsonBackReference
    private UserData sender;

    /** Utilisateur qui reçoit le message */
    @ManyToOne
    @JoinColumn(name = "receiver_id", nullable = false,referencedColumnName = "id")
    @JsonBackReference
    private UserData receiver;

    /** Contenu du message */
    private String content;

    /** Date et heure d'envoi du message */
    private LocalDateTime timestamp = LocalDateTime.now();
}
