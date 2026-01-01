package com.example.GestInfO.service;

import com.example.GestInfO.entity.Filiere;
import com.example.GestInfO.entity.dto.FiliereRequest;

import java.util.List;

public interface FiliereService {


    public Filiere getFiliere(Long id);
    public Filiere saveFiliere(FiliereRequest request);
    public Filiere updateFiliere(Long id, FiliereRequest request);
    public List<Filiere> getAllFilieres();
    public void deleteFiliere(Long id);
}
