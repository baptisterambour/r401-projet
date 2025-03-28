package com.r401.projet.api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Représente un utilisateur dans le système.
 * Cette classe stocke les informations de base d'un utilisateur comme son nom d'utilisateur,
 * son mot de passe et son email.
 */
@Entity
@Data
@ToString
@NoArgsConstructor
public class UserData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Nom d'utilisateur unique */
    private String username;
    
    /** Mot de passe de l'utilisateur */
    private String password;
    
    /** Email unique de l'utilisateur */
    private String email;

    /**
     * Crée un nouvel utilisateur avec les informations de base.
     * @param username Le nom d'utilisateur
     * @param password Le mot de passe
     * @param email L'adresse email
     */
    public UserData(String username, String password, String email) {
        this.username = username;
        this.password = password;
        this.email = email;
    }
}
