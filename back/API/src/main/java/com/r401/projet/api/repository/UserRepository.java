package com.r401.projet.api.repository;

import com.r401.projet.api.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserData, Long> {
    Optional<UserData>  findByEmailAndPassword(String email,String password);
    Optional<UserData> findByUsernameAndPassword(String username, String password);
    Optional<UserData> findByUsername(String username);
    Optional<UserData> findByEmail(String email);
}
