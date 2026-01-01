package com.example.GestInfO.controller;

import com.example.GestInfO.entity.dto.FiliereRequest;
import com.example.GestInfO.service.Imp.FiliereServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/filieres")
public class FiliereController {

    private final FiliereServiceImpl filiereService;

    public FiliereController(FiliereServiceImpl filiereService) {
        this.filiereService = filiereService;
    }

    @GetMapping
    public String listFilieres(Model model) {
        model.addAttribute("filieres", filiereService.getAllFilieres());
        return "filieres/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("filiereRequest", new FiliereRequest("", ""));
        return "filieres/add";
    }

    @PostMapping("/add")
    public String saveFiliere(@ModelAttribute FiliereRequest filiereRequest) {
        filiereService.saveFiliere(filiereRequest);
        return "redirect:/filieres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("filiere", filiereService.getFiliere(id));
        return "filieres/edit";
    }

    @PostMapping("/edit")
    public String updateFiliere(@ModelAttribute FiliereRequest filiereRequest, @RequestParam Long id) {
        filiereService.updateFiliere(id, filiereRequest);
        return "redirect:/filieres";
    }

    @GetMapping("/delete/{id}")
    public String deleteFiliere(@PathVariable Long id) {
        filiereService.deleteFiliere(id);
        return "redirect:/filieres";
    }
}