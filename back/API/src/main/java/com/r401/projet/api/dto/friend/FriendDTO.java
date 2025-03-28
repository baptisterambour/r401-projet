package com.r401.projet.api.dto.friend;

import lombok.Getter;
import lombok.Setter;

/**
 * DTO (Data Transfer Object) pour les informations d'une relation d'amitié.
 * Utilisé pour gérer les connexions entre utilisateurs.
 */
@Getter @Setter
public class FriendDTO {
    /** Nom d'utilisateur qui ajoute l'ami */
    private String adderUser;
    
    /** Nom d'utilisateur qui est ajouté comme ami */
    private String addedUser;
}
