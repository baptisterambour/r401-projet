package com.r401.projet.api.service;

import com.r401.projet.api.dto.UserDTO;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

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


}
