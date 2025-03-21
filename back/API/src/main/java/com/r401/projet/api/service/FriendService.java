package com.r401.projet.api.service;

import com.r401.projet.api.dto.friend.FriendDTO;
import com.r401.projet.api.model.Friend;
import com.r401.projet.api.model.UserData;
import com.r401.projet.api.repository.FriendRepository;
import com.r401.projet.api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FriendService {
    private final UserRepository userRepository;
    private final FriendRepository friendRepository;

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
