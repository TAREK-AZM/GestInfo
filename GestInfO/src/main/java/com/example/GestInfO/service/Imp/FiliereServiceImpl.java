package com.example.GestInfO.service.Imp;

import com.example.GestInfO.dao.FiliereRepository;
import com.example.GestInfO.entity.Filiere;
import com.example.GestInfO.entity.dto.FiliereRequest;
import com.example.GestInfO.service.FiliereService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FiliereServiceImpl implements FiliereService {
    private final FiliereRepository filiereRepository;

    public FiliereServiceImpl(
            FiliereRepository filiereRepository
    ) {
        this.filiereRepository = filiereRepository;
    }

    public Filiere getFiliere(Long id) {
        return filiereRepository.findById(id).orElse(null);
    }

    public Filiere saveFiliere(FiliereRequest request) {
        Filiere existingFiliere = filiereRepository.findByCode(request.code());

        if (existingFiliere != null) {
            throw new IllegalArgumentException("Filiere with code " + request.code() + " already exists.");
        }
        return filiereRepository.save(
                Filiere.builder()
                .code(request.code())
                .nom(request.nom())
                .build()
        );
    }

    public Filiere updateFiliere(Long id, FiliereRequest request) {
        Filiere filiere = filiereRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Filiere with id " + id + " not found."));
        filiere.setCode(request.code());
        filiere.setNom(request.nom());
        return filiereRepository.save(filiere);
    }

    public List<Filiere> getAllFilieres(){
        return filiereRepository.findAll();
    }

    public void deleteFiliere(Long id) {
        filiereRepository.deleteById(id);
    }
}
