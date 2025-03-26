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
            String[] messagesTestDavid = {
                    "Salut David, comment tu vas ?",
                    "Salut Test ! Je vais bien et toi ?",
                    "Ça va aussi, t'as avancé sur le projet ?",
                    "Ouais, j'ai presque fini la partie backend.",
                    "Super ! Faudra qu'on teste ça ensemble.",
                    "Oui, on peut faire ça demain après-midi.",
                    "Parfait, dis-moi à quelle heure.",
                    "Vers 14h, ça te va ?",
                    "Oui nickel. On utilise Discord ?",
                    "Oui, ça sera plus simple pour partager l'écran.",
                    "D'accord, je te ping demain alors.",
                    "Ok ! J'ai hâte de voir ce que t'as fait.",
                    "Moi aussi, j'espère que ça te plaira !",
                    "T'inquiète, j'ai confiance en ton taf.",
                    "Haha merci ! À demain alors."
            };
            for (int i = 0; i < messagesTestDavid.length; i++) {
                ChatMessage message = new ChatMessage(
                        null,
                        (i % 2 == 0) ? test.get() : david.get(),
                        (i % 2 == 0) ? david.get() : test.get(),
                        messagesTestDavid[i],
                        LocalDateTime.now().plusMinutes(i)
                );
                messageRepository.save(message);
            }

            String[] messagesTestTest2 = {
                    "Hey Test2, t'es dispo ce soir ?",
                    "Salut Test ! Ouais, pourquoi ?",
                    "J'ai envie de mater un film, ça te dit ?",
                    "Grave, t'as une idée du film ?",
                    "Pourquoi pas un classique, genre Inception ?"
            };
            for (int i = 0; i < messagesTestTest2.length; i++) {
                ChatMessage message = new ChatMessage(
                        null,
                        (i % 2 == 0) ? test.get() : test2.get(),
                        (i % 2 == 0) ? test2.get() : test.get(),
                        messagesTestTest2[i],
                        LocalDateTime.now().plusMinutes(15 + i)
                );
                messageRepository.save(message);
            }
        } else {
            System.err.println("Erreur lors de l'initialisation des messages : certains utilisateurs sont absents.");
        }
    }
}