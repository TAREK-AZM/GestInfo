package com.example.GestInfO.service.Imp;

import com.example.GestInfO.dao.CoursRepository;
import com.example.GestInfO.dao.DossierAdmRepository;
import com.example.GestInfO.dao.EleveRepository;
import com.example.GestInfO.dao.FiliereRepository;
import com.example.GestInfO.entity.Cours;
import com.example.GestInfO.entity.DossierAdministratif;
import com.example.GestInfO.entity.Eleve;
import com.example.GestInfO.entity.Filiere;
import com.example.GestInfO.entity.dto.EleveFilters;
import com.example.GestInfO.entity.dto.EleveRequest;
import com.example.GestInfO.service.EleveService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class EleveServiceImpl implements EleveService {

    private final EleveRepository eleveRepository;
    private final FiliereRepository filiereRepository;
    private final CoursRepository coursRepository;
    private final DossierAdmRepository dossierAdmRepository;

    public EleveServiceImpl(
            EleveRepository eleveRepository,
            FiliereRepository filiereRepository,
            CoursRepository coursRepository,
            DossierAdmRepository dossierAdmRepository
    ) {
        this.eleveRepository = eleveRepository;
        this.filiereRepository = filiereRepository;
        this.coursRepository = coursRepository;
        this.dossierAdmRepository = dossierAdmRepository;
    }

    @Transactional
    public Eleve saveEleve(EleveRequest request) {

        Filiere filiere = filiereRepository.findById(request.filiereId()).orElse(null);
        Eleve eleve = new Eleve();
        eleve.setNom(request.nom());
        eleve.setPrenom(request.prenom());
        eleve.setFiliere(filiere);
        
        // Automatically assign all courses from the filière
        if (filiere != null) {
            List<Cours> filieresCours = coursRepository.findByFilieresContaining(filiere);
            for (Cours cours : filieresCours) {
                eleve.getCours().add(cours);
                cours.getEleves().add(eleve);
            }
        }
        
        // Also add any manually selected courses
        if(request.coursIds() != null){
            for(Long coursId : request.coursIds()) {
                Cours cours = coursRepository.findById(coursId).orElseThrow(
                        () -> new NoSuchElementException("Cours not found with id: " + coursId)
                );
                if (!eleve.getCours().contains(cours)) {
                    eleve.getCours().add(cours);
                    cours.getEleves().add(eleve);
                }
            }
        }


        Eleve savedEleve = eleveRepository.save(eleve);

        // create the administration dossier and link it to the student
        DossierAdministratif dossierAdministratif = new DossierAdministratif();
        dossierAdministratif.setNumeroInscription(filiere.getCode()+"-"+ Year.now().getValue()+"-"+savedEleve.getId());
        dossierAdministratif.setEleve(savedEleve);

        // CascadeType.ALL in the Eleve entity will handle saving the dossier
        savedEleve.setDossierAdministratif(dossierAdministratif);

        return eleveRepository.save(savedEleve);
    }

    public Eleve getEleveById(Long id) {
        return eleveRepository.findById(id).orElse(null);
    }

    @Transactional
    public Eleve updateEleve(Long id , EleveRequest request) {
        Eleve eleve = eleveRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Eleve not found with id: " + id));

        Filiere oldFiliere = eleve.getFiliere();
        Filiere newFiliere = filiereRepository.findById(request.filiereId()).orElse(null);

        eleve.setNom(request.nom());
        eleve.setPrenom(request.prenom());
        eleve.setFiliere(newFiliere);

        // If filière changed, update course assignments
        if (oldFiliere == null || !oldFiliere.getId().equals(newFiliere.getId())) {
            // Remove old courses from old filière
            if (oldFiliere != null) {
                List<Cours> oldCours = coursRepository.findByFilieresContaining(oldFiliere);
                for (Cours cours : oldCours) {
                    eleve.getCours().remove(cours);
                    cours.getEleves().remove(eleve);
                }
            }
            
            // Add all courses from new filière
            if (newFiliere != null) {
                List<Cours> newCours = coursRepository.findByFilieresContaining(newFiliere);
                for (Cours cours : newCours) {
                    if (!eleve.getCours().contains(cours)) {
                        eleve.getCours().add(cours);
                        cours.getEleves().add(eleve);
                    }
                }
            }
        }

        // Add any manually selected courses
        if (request.coursIds() != null) {
            for(Long coursId : request.coursIds()) {
                coursRepository.findById(coursId).ifPresent(cours -> {
                    if (!eleve.getCours().contains(cours)) {
                        eleve.getCours().add(cours);
                        cours.getEleves().add(eleve);
                    }
                });
            }
        }
        
        return eleveRepository.save(eleve);
    }

    public List<Eleve> getAllEleves(){
        return eleveRepository.findAll();
    }

    public Eleve findEleveByDossierAdmId(Long Id){
        return eleveRepository.findEleveByDossierAdministratifId(Id);
    }

    public List<Eleve> getFilteredEleves(EleveFilters filters){
        return eleveRepository.fillteredEleves(filters);
    }

    public void deleteEleve(Long id) {
        eleveRepository.deleteById(id);
    }

    public List<Cours> getAvailableCoursForEleve(Long eleveId) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new NoSuchElementException("Eleve not found with id: " + eleveId));
        
        if (eleve.getFiliere() != null) {
            return coursRepository.findByFilieresContaining(eleve.getFiliere());
        }
        return List.of();
    }

    @Transactional
    public void enrollEleveToCours(Long eleveId, List<Long> coursIds) {
        Eleve eleve = eleveRepository.findById(eleveId)
                .orElseThrow(() -> new NoSuchElementException("Eleve not found with id: " + eleveId));
        
        // Clear existing courses
        eleve.getCours().clear();
        
        // Add new courses if provided
        if (coursIds != null && !coursIds.isEmpty()) {
            for (Long coursId : coursIds) {
                Cours cours = coursRepository.findById(coursId)
                        .orElseThrow(() -> new NoSuchElementException("Cours not found with id: " + coursId));
                eleve.getCours().add(cours);
                cours.getEleves().add(eleve);
            }
        }
        
        eleveRepository.save(eleve);
    }

}
