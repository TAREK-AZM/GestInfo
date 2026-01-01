package com.example.GestInfO.service;

import com.example.GestInfO.entity.DossierAdministratif;

public interface DossierAdmService {

    public DossierAdministratif saveDossierAdm(DossierAdministratif dossierAdm) ;
    public DossierAdministratif getDossierAdmById(Long id);
    public DossierAdministratif updateDossierAdm(DossierAdministratif dossierAdm) ;
    public DossierAdministratif findDossierAdmByEleveId(Long Id);
    public void deleteDossierAdm(Long id);
}
