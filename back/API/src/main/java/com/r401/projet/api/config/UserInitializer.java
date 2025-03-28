package com.r401.projet.api.config;

import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Component;

/**
 * Classe d'initialisation des utilisateurs de test.
 * Cette classe est responsable de la création des utilisateurs de base
 * au démarrage de l'application si la base de données est vide.
 */
@Component
public class UserInitializer {
    private final UserRepository userRepository;

    public UserInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Initialise les utilisateurs de test dans la base de données.
     * Crée plusieurs utilisateurs avec des identifiants prédéfinis
     * si la base de données est vide.
     */
    public void init() {
        if(userRepository.count() == 0) {
            UserData user = new UserData("Test","1234","test@test.com");
            UserData user2 = new UserData("Test2","1234","test2@test.com");
            UserData user3 = new UserData("Test3","1234","test3@test.com");
            UserData user4 = new UserData("David","1234","david@example.com");
            UserData user5 = new UserData("Emma","1234","emma@example.com");
            UserData user6 = new UserData("Frank","1234","frank@example.com");
            UserData user7 = new UserData("Grace","1234","grace@example.com");
            UserData user8 = new UserData("Hannah","1234","hannah@example.com");
            UserData user9 = new UserData("Isaac","1234","isaac@example.com");

            userRepository.save(user);
            userRepository.save(user2);
            userRepository.save(user3);
            userRepository.save(user4);
            userRepository.save(user5);
            userRepository.save(user6);
            userRepository.save(user7);
            userRepository.save(user8);
            userRepository.save(user9);
        }else {
            System.err.println("Erreur lors de l'ajout d'utilisateur à la base de donnée");
        }
    }
}
