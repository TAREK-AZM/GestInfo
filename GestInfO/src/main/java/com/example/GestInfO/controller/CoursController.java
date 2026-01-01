package com.example.GestInfO.controller;

import com.example.GestInfO.entity.dto.CoursRequest;
import com.example.GestInfO.service.Imp.CoursServiceImpl;
import com.example.GestInfO.service.Imp.FiliereServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cours")
public class CoursController {

    private final CoursServiceImpl coursService;
    private final FiliereServiceImpl filiereService;

    public CoursController(CoursServiceImpl coursService, FiliereServiceImpl filiereService) {
        this.coursService = coursService;
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listCours(Model model) {
        model.addAttribute("cours", coursService.getAllCours());
        return "cours/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("coursRequest", new CoursRequest("", "", null));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/add";
    }

    @PostMapping("/add")
    public String saveCours(@ModelAttribute CoursRequest coursRequest) {
        coursService.saveCour(coursRequest);
        return "redirect:/cours";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("cours", coursService.getCour(id));
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "cours/edit";
    }

    @PostMapping("/edit")
    public String updateCours(@ModelAttribute CoursRequest coursRequest, @RequestParam Long id) {
        coursService.updateCour(id, coursRequest);
        return "redirect:/cours";
    }

    @GetMapping("/delete/{id}")
    public String deleteCours(@PathVariable Long id) {
        coursService.deleteCour(id);
        return "redirect:/cours";
    }
}