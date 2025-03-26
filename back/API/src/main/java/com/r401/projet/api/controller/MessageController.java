package com.r401.projet.api.controller;

import com.r401.projet.api.dto.message.ChatMessageDTO;
import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.service.MessageService;
import com.r401.projet.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    /** POST MAPPING **/
    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody ChatMessageDTO request) {
        messageService.sendMessage(request.getSender(), request.getReceiver(), request.getContent());
        return ResponseEntity.ok("Message envoyé !");
    }

    /** GET MAPPING **/
    @GetMapping("/{username}")
    public ResponseEntity<List<ChatMessage>> getMessages(@PathVariable String username) {
        List<ChatMessage> messages = messageService.getMessages(username);

        if(messages == null) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(messages);
        }
    }

    // TODO à revoir ce nom
    @GetMapping("/distinct/user/convo/of/{username}")
    public ResponseEntity<List<String>> getUsersConvoByUser(@PathVariable String username) {
        List<String> users = messageService.getUsersConvoByUser(username);

        if(users == null) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok().body(users);
        }
    }

    @GetMapping("/of/{user1}/with/{user2}")
    public ResponseEntity<List<ChatMessageDTO>> getMessagesByUser(@PathVariable String user1, @PathVariable String user2) {
        List<ChatMessageDTO> messages = messageService.getMessagesByUsers(user1, user2);
        if (messages == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok().body(messages);
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<ChatMessageDTO>> searchMessages(@RequestParam String keyword) {
        List<ChatMessageDTO> messages = messageService.searchMessagesByKeyword(keyword);
        if (messages.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(messages);
        }
    }
}
