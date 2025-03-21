package com.r401.projet.api.service;

import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.MessageRepository;
import com.r401.projet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;

    public void sendMessage(String senderUsername, String receiverUsername, String content) {
        UserData sender = userRepository.findByUsername(senderUsername)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        UserData receiver = userRepository.findByUsername(receiverUsername)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        ChatMessage message = new ChatMessage();
        message.setSender(sender);
        message.setReceiver(receiver);
        message.setContent(content);
        messageRepository.save(message);

        // Envoi via WebSocket
        messagingTemplate.convertAndSendToUser(
                receiverUsername, "/queue/private-messages", message
        );
    }

    public List<ChatMessage> getMessages(String username) {
        Optional<UserData> user = userRepository.findByUsername(username);

        if(user.isEmpty())
            return null;

        Optional<List<ChatMessage>> message = messageRepository.findChatMessageBySenderId(user.get().getId());
        return message.orElse(null);
    }
}
