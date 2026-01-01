package com.example.GestInfO.entity;


import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cours")
public class Cours {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code_cours" ,unique = true, nullable = false)
    private String code;

    @Column(name = "intitule_cours")
    private String intitule;

    // compositions
    @ManyToMany
    @JoinTable(
            name = "cours_filiere",
            joinColumns = @JoinColumn(name = "cours_id"),
            inverseJoinColumns = @JoinColumn(name = "filiere_id")
    )
    private Set<Filiere> filieres = new HashSet<>();

    @ManyToMany
    @JoinTable(
            name = "cours_eleve",
            joinColumns = @JoinColumn(name = "cours_id"),
            inverseJoinColumns = @JoinColumn(name = "eleve_id")
    )
    private Set<Eleve> eleves = new HashSet<>();
}
