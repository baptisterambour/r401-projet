package com.r401.projet.api.dto.message;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour les informations d'un message.
 * Utilisé pour transférer les messages entre le client et le serveur.
 */
@Getter @Setter
public class ChatMessageDTO {
    /** Nom d'utilisateur de l'expéditeur */
    private String sender;
    
    /** Nom d'utilisateur du destinataire */
    private String receiver;
    
    /** Contenu du message */
    private String content;
    
    /** Date et heure d'envoi du message */
    private String timestamp;
}
