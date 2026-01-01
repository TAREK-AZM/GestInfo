package com.example.GestInfO.dao;

import com.example.GestInfO.entity.Eleve;
import com.example.GestInfO.entity.dto.EleveFilters;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EleveRepository extends JpaRepository<Eleve,Long> {

    Eleve findEleveByDossierAdministratifId(Long id);

    @Query("""
            SELECT e FROM Eleve e
            WHERE (:#{#filters.nom} IS NULL OR e.nom LIKE %:#{#filters.nom}%)
            AND (:#{#filters.prenom} IS NULL OR e.prenom LIKE %:#{#filters.prenom}%)
            AND (:#{#filters.filiereId} IS NULL OR e.filiere.id = :#{#filters.filiereId})
            """)
    List<Eleve> fillteredEleves(EleveFilters filters);
}
