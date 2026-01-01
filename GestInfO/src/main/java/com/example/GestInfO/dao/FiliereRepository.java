package com.example.GestInfO.dao;

import com.example.GestInfO.entity.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FiliereRepository extends JpaRepository<Filiere,Long> {
    Filiere findByCode(String code);
}
