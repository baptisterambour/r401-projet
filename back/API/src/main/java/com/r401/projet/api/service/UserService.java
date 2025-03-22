package com.r401.projet.api.service;

import com.r401.projet.api.dto.user.UserDTO;
import com.r401.projet.api.dto.user.UserLoginDTO;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserData> getUsers() {
        return userRepository.findAll();
    }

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
