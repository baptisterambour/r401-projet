package com.r401.projet.api.service;

import com.r401.projet.api.dto.friend.FriendDTO;
import com.r401.projet.api.model.Friend;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.FriendRepository;
import com.r401.projet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Service gérant les relations d'amitié entre utilisateurs.
 * Cette classe fournit les méthodes pour gérer les connexions entre utilisateurs,
 * comme l'ajout d'amis.
 */
@Service
@RequiredArgsConstructor
public class FriendService {
    private final UserRepository userRepository;
    private final FriendRepository friendRepository;

    /**
     * Ajoute une nouvelle relation d'amitié entre deux utilisateurs.
     * @param request Les informations de la relation d'amitié à créer
     * @throws IllegalArgumentException Si l'un des utilisateurs n'existe pas
     */
    public void addFriend(FriendDTO request) {
        UserData adder = userRepository.findByUsername(request.getAdderUser())
                .orElseThrow(() -> new IllegalArgumentException("Adder user not found"));
        UserData added = userRepository.findByUsername(request.getAddedUser())
                .orElseThrow(() -> new IllegalArgumentException("Added user not found"));

        Friend friend = new Friend();
        friend.setFriendOne(adder);
        friend.setFriendTwo(added);

        friendRepository.save(friend);
    }
}
