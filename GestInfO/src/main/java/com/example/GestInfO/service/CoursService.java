package com.example.GestInfO.service;

import com.example.GestInfO.entity.Cours;
import com.example.GestInfO.entity.dto.CoursFilters;
import com.example.GestInfO.entity.dto.CoursRequest;

import java.util.List;

public interface CoursService {

    public Cours getCour(Long id) ;

    public Cours saveCour(CoursRequest request) ;

    public Cours updateCour(Long id,CoursRequest request) ;

    public List<Cours> getAllCours();

    public List<Cours> getFilteredCours(CoursFilters filters);

    public void deleteCour(Long id) ;

}
