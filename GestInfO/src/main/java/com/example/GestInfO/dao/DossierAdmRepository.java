package com.example.GestInfO.dao;


import com.example.GestInfO.entity.DossierAdministratif;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DossierAdmRepository extends JpaRepository<DossierAdministratif, Long> {

    DossierAdministratif findDossierAdministratifByEleveId(Long id);
}
