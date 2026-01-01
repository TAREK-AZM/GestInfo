package com.example.GestInfO.dao;

import com.example.GestInfO.entity.Cours;
import com.example.GestInfO.entity.dto.CoursFilters;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CoursRepository extends JpaRepository<Cours, Long> {

    @Query("""
            SELECT c FROM Cours c
            LEFT JOIN c.filieres f
            WHERE (:#{#filters.code} IS NULL OR c.code LIKE %:#{#filters.code}%)
            AND (:#{#filters.intitule} IS NULL OR c.intitule LIKE %:#{#filters.intitule}%)
            AND (:#{#filters.filiereId} IS NULL OR f.id = :#{#filters.filiereId})
    """)
    List<Cours> filteredCours(CoursFilters filters);

    List<Cours> findByFilieresContaining(com.example.GestInfO.entity.Filiere filiere);
}
