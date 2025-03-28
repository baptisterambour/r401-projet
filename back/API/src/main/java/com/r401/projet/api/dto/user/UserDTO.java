package com.r401.projet.api.dto.user;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour les informations d'un utilisateur.
 * Utilisé pour transférer les données d'utilisateur entre le client et le serveur.
 */
@Getter
@Setter
public class UserDTO {
    /** Nom d'utilisateur unique */
    String username;
    
    /** Mot de passe de l'utilisateur */
    String password;
    
    /** Email unique de l'utilisateur */
    String email;
}
