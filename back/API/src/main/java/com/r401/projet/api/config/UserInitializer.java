package com.r401.projet.api.config;

import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserInitializer {
    private final UserRepository userRepository;

    public UserInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void init() {
        if(userRepository.count() == 0) {
            UserData user = new UserData("Test","1234","test@test.com");
            UserData user2 = new UserData("Test2","1234","test2@test.com");
            UserData user3 = new UserData("Test3","1234","test3@test.com");
            userRepository.save(user);
            userRepository.save(user2);
            userRepository.save(user3);

        }else {
            System.err.println("Erreur lors de l'ajout d'utilisateur à la base de donnée");
        }
    }
}
