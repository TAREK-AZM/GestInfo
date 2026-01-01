package com.example.GestInfO.entity.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.NonNull;

import java.util.Set;


public record CoursRequest(
    @NotBlank(message = "Code cannot be empty")
    String code,
    @NotBlank(message = "Intitule cannot be empty")
    String intitule,
    @NotBlank(message = "The cours must belong to at least one filiere")
    Set<Long> filiereIds
) {
}
