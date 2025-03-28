package com.r401.projet.api.controller;

import com.r401.projet.api.dto.user.UserDTO;
import com.r401.projet.api.dto.user.UserLoginDTO;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Contrôleur REST pour la gestion des utilisateurs.
 * Fournit les endpoints pour la création, la connexion et la récupération des utilisateurs.
 */
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    /**
     * Récupère tous les utilisateurs du système.
     * @return Liste de tous les utilisateurs ou 204 si aucun utilisateur n'existe
     */
    @GetMapping("/all")
    public ResponseEntity<List<UserData>> getAllUsers() {
        List<UserData> users = userService.getUsers();
        if(users.isEmpty())
            return ResponseEntity.noContent().build();
        else
            return ResponseEntity.ok(users);
    }

    /**
     * Crée un nouvel utilisateur dans le système.
     * @param dto Les données de l'utilisateur à créer
     * @return L'utilisateur créé ou 400 si la création échoue
     */
    @PostMapping("/create")
    public ResponseEntity<UserData> createUser(@RequestBody UserDTO dto) {
        try {
            UserData newUser = userService.createUser(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    /**
     * Authentifie un utilisateur.
     * @param dto Les informations de connexion
     * @return L'utilisateur authentifié ou 401 si l'authentification échoue
     */
    @PostMapping("/login")
    public ResponseEntity<UserData> login(@RequestBody UserLoginDTO dto) {
        UserData user = userService.loginUser(dto);

        if (user == null)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        else
            return ResponseEntity.ok(user);
    }
}
