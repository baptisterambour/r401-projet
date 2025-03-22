package com.r401.projet.api.dto.message;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ChatMessageDTO {
    private String sender;
    private String receiver;
    private String content;
    private String timestamp;
}
