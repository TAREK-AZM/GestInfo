package com.example.GestInfO.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "dossiers_administratifs")
public class DossierAdministratif {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_inscription", unique = true, nullable = false)
    private String numeroInscription;

    @Column(name = "date_creation_dossier", nullable = false,updatable = false)
    private LocalDateTime dateCreation;

    @PrePersist
    private void OnCreate() {
        this.dateCreation = LocalDateTime.now();
    }

    @OneToOne
    @JoinColumn(name = "eleve_id", unique = true)
    @JsonBackReference
    private Eleve eleve;
}
