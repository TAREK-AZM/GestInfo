package com.example.GestInfO.entity.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record EleveRequest(
        @NotBlank(message = "Nom cannot be empty")
        String nom,
        @NotBlank(message = "Prenom cannot be empty")
        String prenom,
        @NotNull(message = "Student must be registered to a filiere")
        Long filiereId,
        List<Long> coursIds
) {
}
