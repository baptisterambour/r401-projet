package com.r401.projet.api.controller;

import com.r401.projet.api.dto.message.ChatMessageDTO;
import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.service.MessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody ChatMessageDTO request) {
        messageService.sendMessage(request.getSender(), request.getReceiver(), request.getContent());
        return ResponseEntity.ok("Message envoyé !");
    }

    @GetMapping("/{username}")
    public ResponseEntity<List<ChatMessage>> getMessages(@PathVariable String username) {
        List<ChatMessage> messages = messageService.getMessages(username);

        if(messages == null) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(messages);
        }
    }
}
