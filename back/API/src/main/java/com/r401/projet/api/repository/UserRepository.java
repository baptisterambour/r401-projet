package com.r401.projet.api.repository;

import com.r401.projet.api.model.UserData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserData, Long> {

}
