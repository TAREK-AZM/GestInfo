package com.example.GestInfO.service.Imp;

import com.example.GestInfO.dao.CoursRepository;
import com.example.GestInfO.dao.FiliereRepository;
import com.example.GestInfO.entity.Cours;
import com.example.GestInfO.entity.Filiere;
import com.example.GestInfO.entity.dto.CoursFilters;
import com.example.GestInfO.entity.dto.CoursRequest;
import com.example.GestInfO.service.CoursService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@Transactional
public class CoursServiceImpl implements CoursService {

    private final CoursRepository coursRepository;
    private final FiliereRepository filiereRepository;

    public CoursServiceImpl(
            CoursRepository coursRepository,
            FiliereRepository filiereRepository
    ) {
        this.coursRepository = coursRepository;
        this.filiereRepository = filiereRepository;
    }

    public Cours getCour(Long id) {
        return coursRepository.findById(id).orElseThrow(
                () -> new NoSuchElementException("Cours with id " + id + " does not exist.")
        );
    }

    public Cours saveCour(CoursRequest request) {

        Set<Filiere> existingFilieres = request.filiereIds().stream()
                .map(id -> filiereRepository.findById(id)
                        .orElseThrow(() -> new NoSuchElementException("Filiere not found with id: " + id))
                ).collect(Collectors.toSet());

        Cours newCours = new Cours();
        newCours.setCode(request.code());
        newCours.setIntitule(request.intitule());
        newCours.setFilieres(existingFilieres);

        return coursRepository.save(newCours);
    }

    public Cours updateCour(Long id , CoursRequest request) {

        Cours existingCours = coursRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Cours with id " + id + " does not exist."));

        existingCours.setCode(request.code());
        existingCours.setIntitule(request.intitule());

        Set<Filiere> existingFilieres = request.filiereIds().stream()
                .map(filiereId -> filiereRepository.findById(filiereId)
                        .orElseThrow(() -> new NoSuchElementException("Filiere not found with id: " + filiereId))
                ).collect(Collectors.toSet());


        existingCours.setFilieres(existingFilieres);

        return coursRepository.save(existingCours);
    }

    public List<Cours> getAllCours(){
        return coursRepository.findAll();
    }

    public List<Cours> getFilteredCours(CoursFilters filters){
        return coursRepository.filteredCours(filters);
    }


    public void deleteCour(Long id) {

        coursRepository.deleteById(id);
    }

}
