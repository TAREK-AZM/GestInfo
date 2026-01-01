package com.example.GestInfO.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "filieres")
public class Filiere {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "code", unique = true, nullable = false)
    private String code;

    @Column(name = "nom", length = 500)
    private String nom;

    // compositions

    @OneToMany(mappedBy = "filiere")
    private List<Eleve> eleves;

    @ManyToMany(mappedBy = "filieres")
    private Set<Cours> cours = new HashSet<>();
}
