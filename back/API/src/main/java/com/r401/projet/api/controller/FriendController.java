package com.r401.projet.api.controller;

import com.r401.projet.api.dto.friend.FriendDTO;
import com.r401.projet.api.service.FriendService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Contrôleur REST pour la gestion des relations d'amitié.
 * Fournit les endpoints pour l'ajout d'amis entre utilisateurs.
 */
@RestController
@RequestMapping("/friends")
@RequiredArgsConstructor
public class FriendController {

    private final FriendService friendService;

    /**
     * Ajoute une nouvelle relation d'amitié entre deux utilisateurs.
     * @param request Les informations de la relation d'amitié à créer
     * @return Message de confirmation ou erreur si l'ajout échoue
     */
    @PostMapping("/add")
    public ResponseEntity<String> addFriend(@RequestBody FriendDTO request) {
        friendService.addFriend(request);
        return ResponseEntity.ok("Ami ajouté");
    }
}
