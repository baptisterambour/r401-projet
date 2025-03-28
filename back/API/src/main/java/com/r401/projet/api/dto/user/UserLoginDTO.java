package com.r401.projet.api.dto.user;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour les informations de connexion d'un utilisateur.
 * Utilisé pour l'authentification des utilisateurs.
 */
@Getter
@Setter
public class UserLoginDTO {
    /** Nom d'utilisateur ou email */
    String usernameOrEmail;
    
    /** Mot de passe de l'utilisateur */
    String password;
}
