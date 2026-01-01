package com.example.GestInfO.controller;

import com.example.GestInfO.service.Imp.DossierAdmServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/api/v1/dossieradm")
public class DossierAdmController {

    private final DossierAdmServiceImpl dossierAdmService;

    public DossierAdmController(DossierAdmServiceImpl dossierAdmService) {

        this.dossierAdmService = dossierAdmService;
    }

    //Todo:  get, post, put, delete methods will be added here in the future

}
