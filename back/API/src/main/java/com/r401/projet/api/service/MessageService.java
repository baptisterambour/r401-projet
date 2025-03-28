package com.r401.projet.api.service;

import com.r401.projet.api.dto.message.ChatMessageDTO;
import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.MessageRepository;
import com.r401.projet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Service gérant les opérations liées aux messages.
 * Cette classe fournit les méthodes pour l'envoi, la récupération et la recherche
 * de messages entre utilisateurs.
 */
@Service
@RequiredArgsConstructor
public class MessageService {
    private final MessageRepository messageRepository;
    private final UserRepository userRepository;
    private final SimpMessagingTemplate messagingTemplate;

    /**
     * Envoie un message d'un utilisateur à un autre.
     * @param senderUsername Nom d'utilisateur de l'expéditeur
     * @param receiverUsername Nom d'utilisateur du destinataire
     * @param content Contenu du message
     * @throws RuntimeException Si l'expéditeur ou le destinataire n'existe pas
     */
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

    /**
     * Récupère tous les messages envoyés par un utilisateur.
     * @param username Nom d'utilisateur
     * @return Liste des messages envoyés par l'utilisateur
     */
    public List<ChatMessage> getMessages(String username) {
        Optional<UserData> user = userRepository.findByUsername(username);

        if(user.isEmpty())
            return null;

        Optional<List<ChatMessage>> message = messageRepository.findChatMessageBySenderId(user.get().getId());
        return message.orElse(null);
    }

    /**
     * Récupère la liste des utilisateurs avec lesquels un utilisateur a échangé des messages.
     * @param username Nom d'utilisateur
     * @return Liste des noms d'utilisateurs
     */
    public List<String> getUsersConvoByUser(String username) {
        Optional<UserData> userMabye = userRepository.findByUsername(username);

        if(userMabye.isEmpty())
            return null;

        UserData user = userMabye.get();

        Optional<List<UserData>> users = messageRepository.findDistinctUsersByMessagesWithUserOrdered(user.getId());

        if(users.isEmpty())
            return null;
        else {
            List<String> usernames = new ArrayList<>();

            for(UserData userData : users.get()) {
                usernames.add(userData.getUsername());
            }

            return usernames;
        }
    }

    /**
     * Récupère l'historique des messages entre deux utilisateurs.
     * @param username1 Premier utilisateur
     * @param username2 Deuxième utilisateur
     * @return Liste des messages échangés entre les deux utilisateurs
     */
    public List<ChatMessageDTO> getMessagesByUsers(String username1, String username2) {
        Optional<UserData> user1Maybe = userRepository.findByUsername(username1);
        Optional<UserData> user2Maybe = userRepository.findByUsername(username2);

        if(user1Maybe.isEmpty() || user2Maybe.isEmpty()) {
            return null;
        }

        UserData user1 = user1Maybe.get();
        UserData user2 = user2Maybe.get();

        Optional<List<ChatMessage>> messageList = messageRepository.findMessagesBetweenUsers(user1.getId(), user2.getId());

        if (messageList.isEmpty()) {
            return null;
        }

        List<ChatMessageDTO> messageDTOList = new ArrayList<>();

        for (ChatMessage message : messageList.get()) {
            ChatMessageDTO dto = new ChatMessageDTO();
            dto.setContent(message.getContent());
            dto.setSender(message.getSender().getUsername());
            dto.setReceiver(message.getReceiver().getUsername());
            dto.setTimestamp(message.getTimestamp().toString());

            messageDTOList.add(dto);
        }

        return messageDTOList;
    }

    /**
     * Recherche des messages contenant un mot-clé spécifique.
     * @param keyword Le mot-clé à rechercher
     * @return Liste des messages contenant le mot-clé
     */
    public List<ChatMessageDTO> searchMessagesByKeyword(String username, String keyword) {
        Optional<List<ChatMessage>> messages = messageRepository.findMessagesByContent(username, keyword);

        if (messages.isEmpty()) {
            return new ArrayList<>();
        }

        List<ChatMessageDTO> messageDTOList = new ArrayList<>();

        for (ChatMessage message : messages.get()) {
            ChatMessageDTO dto = new ChatMessageDTO();
            dto.setContent(message.getContent());
            dto.setSender(message.getSender().getUsername());
            dto.setReceiver(message.getReceiver().getUsername());
            dto.setTimestamp(message.getTimestamp().toString());
            messageDTOList.add(dto);
        }

        return messageDTOList;
    }

    /**
     * Récupère tous les messages liés à un utilisateur spécifique.
     * @param user Nom d'utilisateur
     * @return Liste des messages liés à l'utilisateur
     */
    public List<ChatMessageDTO> searchAllMessagesByUser(String user) {
        Optional<List<ChatMessage>> messages = messageRepository.findAllMessageByUsername(user);

        if (messages.isEmpty()) {
            return new ArrayList<>();
        }

        List<ChatMessageDTO> messageDTOList = new ArrayList<>();

        for (ChatMessage message : messages.get()) {
            ChatMessageDTO dto = new ChatMessageDTO();
            dto.setContent(message.getContent());
            dto.setSender(message.getSender().getUsername());
            dto.setReceiver(message.getReceiver().getUsername());
            dto.setTimestamp(message.getTimestamp().toString());
            messageDTOList.add(dto);
        }

        return messageDTOList;
    }
}
