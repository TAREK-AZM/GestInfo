package com.example.GestInfO.controller;

import com.example.GestInfO.entity.dto.EleveRequest;
import com.example.GestInfO.service.Imp.EleveServiceImpl;
import com.example.GestInfO.service.Imp.FiliereServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/eleves")
public class EleveController {

    private final EleveServiceImpl eleveService;
    private final FiliereServiceImpl filiereService;

    public EleveController(EleveServiceImpl eleveService, FiliereServiceImpl filiereService) {
        this.eleveService = eleveService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listEleves(Model model) {
        model.addAttribute("eleves", eleveService.getAllEleves());
        return "eleves/list";
    }

    @GetMapping("/details/{id}")
    public String showDetails(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        return "eleves/details";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("eleveRequest", new EleveRequest("", "", null, null));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/add";
    }

    @PostMapping("/add")
    public String saveEleve(@ModelAttribute EleveRequest eleveRequest) {
        eleveService.saveEleve(eleveRequest);
        return "redirect:/eleves";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "eleves/edit";
    }

    @PostMapping("/edit")
    public String updateEleve(@ModelAttribute EleveRequest eleveRequest, @RequestParam Long id) {
        eleveService.updateEleve(id, eleveRequest);
        return "redirect:/eleves";
    }

    @GetMapping("/delete/{id}")
    public String deleteEleve(@PathVariable Long id) {
        eleveService.deleteEleve(id);
        return "redirect:/eleves";
    }

    @GetMapping("/enroll/{id}")
    public String showEnrollForm(@PathVariable Long id, Model model) {
        model.addAttribute("eleve", eleveService.getEleveById(id));
        model.addAttribute("allCours", eleveService.getAvailableCoursForEleve(id));
        return "eleves/enroll";
    }

    @PostMapping("/enroll")
    public String enrollCours(@RequestParam Long eleveId,
                              @RequestParam(required = false) List<Long> coursIds) {
        eleveService.enrollEleveToCours(eleveId, coursIds);
        return "redirect:/eleves/details/" + eleveId;
    }
}