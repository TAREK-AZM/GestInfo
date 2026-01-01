package com.example.GestInfO.service.Imp;

import com.example.GestInfO.dao.DossierAdmRepository;
import com.example.GestInfO.entity.DossierAdministratif;
import com.example.GestInfO.service.DossierAdmService;
import org.springframework.stereotype.Service;

@Service
public class DossierAdmServiceImpl implements DossierAdmService {

    private final DossierAdmRepository dossierAdmRepository;

    public DossierAdmServiceImpl(DossierAdmRepository dossierAdmRepository) {
        this.dossierAdmRepository = dossierAdmRepository;
    }

    public DossierAdministratif saveDossierAdm(DossierAdministratif dossierAdm) {
        return dossierAdmRepository.save(dossierAdm);
    }

    public DossierAdministratif getDossierAdmById(Long id) {
        return dossierAdmRepository.findById(id).orElse(null);
    }

    public DossierAdministratif updateDossierAdm(
            DossierAdministratif dossierAdm) {
        return dossierAdmRepository.save(dossierAdm);
    }

    public DossierAdministratif findDossierAdmByEleveId(Long Id){
        return dossierAdmRepository.findDossierAdministratifByEleveId(Id);
    }

    public void deleteDossierAdm(Long id) {
        dossierAdmRepository.deleteById(id);
    }

}
