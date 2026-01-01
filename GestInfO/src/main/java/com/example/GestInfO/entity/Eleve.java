package com.example.GestInfO.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.*;
import java.util.HashSet;
import java.util.Set;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "eleves")
public class Eleve implements Comparable<Eleve> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "nom_eleve")
    private String nom;

    @Column(name = "prenom_eleve")
    private String prenom;


    // compositions
    @ManyToOne
    @JoinColumn(name = "filiere_id")
    private Filiere filiere;

    @ManyToMany(mappedBy = "eleves")
    private Set<Cours> cours = new HashSet<>();

    @OneToOne(mappedBy = "eleve",fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JsonManagedReference
    private DossierAdministratif dossierAdministratif;

    public String toString(

    ) {
        return this.prenom + " " + this.nom;
    }


    @Override
    public int compareTo(Eleve o) {
        return this.id.compareTo(o.id);
    }

}
