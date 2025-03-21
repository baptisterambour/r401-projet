package com.r401.projet.api.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Friend {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "friendone_id", nullable = false, referencedColumnName = "id")
    @JsonBackReference
    private UserData friendOne;

    @ManyToOne
    @JoinColumn(name = "friendtwo_id",nullable = false,referencedColumnName = "id")
    @JsonManagedReference
    private UserData friendTwo;

}
