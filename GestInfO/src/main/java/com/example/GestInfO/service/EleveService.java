package com.example.GestInfO.service;

import com.example.GestInfO.entity.Eleve;
import com.example.GestInfO.entity.dto.EleveFilters;
import com.example.GestInfO.entity.dto.EleveRequest;

import java.util.List;

public interface EleveService {


    public Eleve saveEleve(EleveRequest request);

    public Eleve getEleveById(Long id) ;

    public Eleve updateEleve(Long id, EleveRequest request);
    public List<Eleve> getAllEleves();
    public Eleve findEleveByDossierAdmId(Long Id);
    public List<Eleve> getFilteredEleves(EleveFilters filters);
    public void deleteEleve(Long id);
}
