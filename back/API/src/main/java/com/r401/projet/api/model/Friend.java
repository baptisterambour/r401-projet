package com.r401.projet.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

/**
 * Représente une relation d'amitié entre deux utilisateurs.
 * Cette classe permet de gérer les connexions entre utilisateurs dans le système.
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Friend {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Premier utilisateur dans la relation d'amitié */
    @ManyToOne
    @JoinColumn(name = "friendone_id", nullable = false, referencedColumnName = "id")
    @JsonBackReference
    private UserData friendOne;

    /** Deuxième utilisateur dans la relation d'amitié */
    @ManyToOne
    @JoinColumn(name = "friendtwo_id",nullable = false,referencedColumnName = "id")
    @JsonManagedReference
    private UserData friendTwo;

}
