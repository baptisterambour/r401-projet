package com.r401.projet.api.service;

import com.r401.projet.api.dto.user.UserDTO;
import com.r401.projet.api.dto.user.UserLoginDTO;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Service gérant les opérations liées aux utilisateurs.
 * Cette classe fournit les méthodes pour la gestion des utilisateurs,
 * incluant la création, la connexion et la récupération des utilisateurs.
 */
@Service
public class UserService {
    private final UserRepository userRepository;

    /**
     * Constructeur du service utilisateur.
     * @param userRepository Le repository pour accéder aux données utilisateur
     */
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    /**
     * Récupère tous les utilisateurs du système.
     * @return Liste de tous les utilisateurs
     */
    public List<UserData> getUsers() {
        return userRepository.findAll();
    }

    /**
     * Crée un nouvel utilisateur dans le système.
     * @param dto Les données de l'utilisateur à créer
     * @return L'utilisateur créé
     * @throws RuntimeException Si l'utilisateur existe déjà ou si les données sont invalides
     */
    public UserData createUser(UserDTO dto) throws RuntimeException {
        if(userRepository.findByUsername(dto.getUsername()).isPresent() || userRepository.findByEmail(dto.getEmail()).isPresent())
            throw new RuntimeException("L'utilisateur existe déjà");

        UserData user = new UserData();
        if(dto.getEmail() != null && dto.getUsername() != null && dto.getPassword() != null) {
            user.setEmail(dto.getEmail());
            user.setUsername(dto.getUsername());
            user.setPassword(dto.getPassword());
        }else{
            throw new RuntimeException();
        }

        return userRepository.save(user);
    }

    /**
     * Authentifie un utilisateur avec son nom d'utilisateur/email et mot de passe.
     * @param dto Les informations de connexion
     * @return L'utilisateur authentifié ou null si l'authentification échoue
     */
    public UserData loginUser(UserLoginDTO dto) {
        Optional<UserData> userByEmail = userRepository.findByEmailAndPassword(dto.getUsernameOrEmail(), dto.getPassword());
        Optional<UserData> userByUsername = userRepository.findByUsernameAndPassword(dto.getUsernameOrEmail(), dto.getPassword());

        if(userByEmail.isPresent())
            return userByEmail.get();
        else if (userByUsername.isPresent())
            return userByUsername.get();

        return null;
    }
}
