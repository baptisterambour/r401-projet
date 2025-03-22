package com.r401.projet.api.controller;

import com.r401.projet.api.dto.user.UserDTO;
import com.r401.projet.api.dto.user.UserLoginDTO;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    /** GET MAPPING **/
    @GetMapping("/all")
    public ResponseEntity<List<UserData>> getAllUsers() {
        List<UserData> users = userService.getUsers();
        if(users.isEmpty())
            return ResponseEntity.noContent().build();
        else
            return ResponseEntity.ok(users);

    }

    /** POST MAPPING **/
    @PostMapping("/create")
    public ResponseEntity<UserData> createUser(@RequestBody UserDTO dto) {
        try {
            UserData newUser = userService.createUser(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(newUser);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UserData> login(@RequestBody UserLoginDTO dto) {
        UserData user = userService.loginUser(dto);

        //TODO faire la différence entre l'utilisateur n'existe pas et ce n'est pas le bon mdp

        if (user == null)
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        else
            return ResponseEntity.ok(user);
    }

}
