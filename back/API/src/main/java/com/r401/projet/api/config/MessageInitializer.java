package com.r401.projet.api.config;

import com.r401.projet.api.model.ChatMessage;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.MessageRepository;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class MessageInitializer {
    private final UserRepository userRepository;
    private final MessageRepository messageRepository;

    public MessageInitializer(UserRepository userRepository, MessageRepository messageRepository) {
        this.userRepository = userRepository;
        this.messageRepository = messageRepository;
    }

    @PostConstruct
    public void init() {
        Optional<UserData> test = userRepository.findByUsername("Test");
        Optional<UserData> test2 = userRepository.findByUsername("Test2");
        Optional<UserData> david = userRepository.findByUsername("David");

        if (test.isPresent() && test2.isPresent() && david.isPresent()) {
            LocalDateTime time = LocalDateTime.now().minusDays(6).withHour(9).withMinute(30);

            // Conversation entre Test et David
            saveMessage(test.get(), david.get(), "Salut David, comment tu vas ?", time);
            time = time.plusMinutes(10);
            saveMessage(david.get(), test.get(), "Salut Test ! Je vais bien et toi ?", time);
            time = time.plusMinutes(5);
            saveMessage(test.get(), david.get(), "Ça va aussi, t'as avancé sur le projet ?", time);
            time = time.plusHours(3); // Pause travail
            saveMessage(david.get(), test.get(), "Ouais, j'ai presque fini la partie backend.", time);
            time = time.plusMinutes(15);
            saveMessage(test.get(), david.get(), "Super ! Faudra qu'on teste ça ensemble.", time);
            time = time.plusDays(1).withHour(14); // Jour suivant, après-midi
            saveMessage(david.get(), test.get(), "Oui, on peut faire ça demain après-midi.", time);
            time = time.plusMinutes(10);
            saveMessage(test.get(), david.get(), "Parfait, dis-moi à quelle heure.", time);
            time = time.plusMinutes(7);
            saveMessage(david.get(), test.get(), "Vers 14h, ça te va ?", time);
            time = time.plusMinutes(2);
            saveMessage(test.get(), david.get(), "Oui nickel. On utilise Discord ?", time);
            time = time.plusMinutes(8);
            saveMessage(david.get(), test.get(), "Oui, ça sera plus simple pour partager l'écran.", time);
            time = time.plusMinutes(6);
            saveMessage(test.get(), david.get(), "D'accord, je te ping demain alors.", time);
            time = time.plusDays(2).withHour(10).withMinute(45); // Deux jours après, matin
            saveMessage(david.get(), test.get(), "Ok ! J'ai hâte de voir ce que t'as fait.", time);
            time = time.plusMinutes(5);
            saveMessage(test.get(), david.get(), "Moi aussi, j'espère que ça te plaira !", time);
            time = time.plusMinutes(12);
            saveMessage(david.get(), test.get(), "T'inquiète, j'ai confiance en ton taf.", time);
            time = time.plusHours(4); // Pause longue
            saveMessage(test.get(), david.get(), "Haha merci ! À demain alors.", time);

            // Conversation entre Test et Test2
            time = LocalDateTime.now().minusDays(3).withHour(19).withMinute(30);
            saveMessage(test.get(), test2.get(), "Hey Test2, t'es dispo ce soir ?", time);
            time = time.plusMinutes(8);
            saveMessage(test2.get(), test.get(), "Salut Test ! Ouais, pourquoi ?", time);
            time = time.plusMinutes(3);
            saveMessage(test.get(), test2.get(), "J'ai envie de mater un film, ça te dit ?", time);
            time = time.plusMinutes(15);
            saveMessage(test2.get(), test.get(), "Grave, t'as une idée du film ?", time);
            time = time.plusMinutes(10);
            saveMessage(test.get(), test2.get(), "Pourquoi pas un classique, genre Inception ?", time);
            time = time.plusMinutes(5);
            saveMessage(test2.get(), test.get(), "Bonne idée, on regarde ça vers 21h ?", time);
            time = time.plusMinutes(30);
            saveMessage(test.get(), test2.get(), "Parfait, à tout à l’heure !", time);

        } else {
            System.err.println("Erreur lors de l'initialisation des messages : certains utilisateurs sont absents.");
        }
    }

    private void saveMessage(UserData sender, UserData receiver, String content, LocalDateTime timestamp) {
        ChatMessage message = new ChatMessage(null, sender, receiver, content, timestamp);
        messageRepository.save(message);
    }
}