package com.r401.projet.api.controller;

import com.r401.projet.api.dto.message.ChatMessageDTO;
import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.service.MessageService;
import com.r401.projet.api.service.UserService;
import jakarta.websocket.server.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Contrôleur REST pour la gestion des messages.
 * Fournit les endpoints pour l'envoi, la récupération et la recherche de messages.
 */
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/messages")
@RequiredArgsConstructor
public class MessageController {
    private final MessageService messageService;

    /**
     * Envoie un message d'un utilisateur à un autre.
     * @param request Les informations du message à envoyer
     * @return Message de confirmation ou erreur si l'envoi échoue
     */
    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody ChatMessageDTO request) {
        messageService.sendMessage(request.getSender(), request.getReceiver(), request.getContent());
        return ResponseEntity.ok("Message envoyé !");
    }

    /**
     * Récupère tous les messages envoyés par un utilisateur.
     * @param username Nom d'utilisateur
     * @return Liste des messages ou 404 si l'utilisateur n'existe pas
     */
    @GetMapping("/{username}")
    public ResponseEntity<List<ChatMessage>> getMessages(@PathVariable String username) {
        List<ChatMessage> messages = messageService.getMessages(username);

        if(messages == null) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(messages);
        }
    }

    /**
     * Récupère la liste des utilisateurs avec lesquels un utilisateur a échangé des messages.
     * @param username Nom d'utilisateur
     * @return Liste des noms d'utilisateurs ou 404 si l'utilisateur n'existe pas
     */
    @GetMapping("/distinct/user/convo/of/{username}")
    public ResponseEntity<List<String>> getUsersConvoByUser(@PathVariable String username) {
        List<String> users = messageService.getUsersConvoByUser(username);

        if(users == null) {
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok().body(users);
        }
    }

    /**
     * Récupère l'historique des messages entre deux utilisateurs.
     * @param user1 Premier utilisateur
     * @param user2 Deuxième utilisateur
     * @return Liste des messages ou 404 si l'un des utilisateurs n'existe pas
     */
    @GetMapping("/of/{user1}/with/{user2}")
    public ResponseEntity<List<ChatMessageDTO>> getMessagesByUser(@PathVariable String user1, @PathVariable String user2) {
        List<ChatMessageDTO> messages = messageService.getMessagesByUsers(user1, user2);
        if (messages == null) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok().body(messages);
        }
    }

    /**
     * Recherche des messages contenant un mot-clé spécifique.
     * @param keyword Le mot-clé à rechercher
     * @return Liste des messages ou 404 si aucun message ne correspond
     */
    @GetMapping("/search/{user}")
    public ResponseEntity<List<ChatMessageDTO>> searchMessages(@PathVariable String user, @RequestParam String keyword) {
        List<ChatMessageDTO> messages = messageService.searchMessagesByKeyword(user, keyword);
        if (messages.isEmpty()) {
            return ResponseEntity.notFound().build();
        } else {
            return ResponseEntity.ok(messages);
        }
    }

    /**
     * Récupère tous les messages liés à un utilisateur spécifique.
     * @param user Nom d'utilisateur
     * @return Liste des messages ou 404 si l'utilisateur n'existe pas
     */
    @GetMapping("/of/{user}")
    public ResponseEntity<List<ChatMessageDTO>> getMessagesByUser(@PathVariable String user) {
        List<ChatMessageDTO> messages = messageService.searchAllMessagesByUser(user);
        if (messages.isEmpty())
            return ResponseEntity.notFound().build();
        else
            return ResponseEntity.ok().body(messages);
    }
}
